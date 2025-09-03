const amqp = require('amqplib');
const express = require('express');
const app = express();

// Middleware
app.use(express.json());

// Configuration
const PORT = process.env.PORT || 3002;
const RABBITMQ_URL = process.env.RABBITMQ_URL || 'amqp://localhost';
const PAYMENTS_QUEUE = 'payments_queue';
const PAYMENTS_EXCHANGE = 'payments_exchange';

// In-memory storage for processed payments (in production, use database)
const processedPayments = new Map();

// Payment processing function
async function processPayment(paymentData) {
    console.log(`Processing payment for order ${paymentData.orderId}, amount: $${paymentData.amount}`);

    // Simulate payment processing logic
    return new Promise((resolve, reject) => {
        // Mock payment gateway delay
        setTimeout(() => {
            // Simulate 95% success rate
            const success = Math.random() > 0.05;

            if (success) {
                const transactionId = `TXN_${Date.now()}_${paymentData.orderId}`;
                console.log(`Payment successful for order ${paymentData.orderId}, transaction: ${transactionId}`);

                // Store processed payment
                processedPayments.set(paymentData.orderId, {
                    ...paymentData,
                    transactionId,
                    status: 'completed',
                    processedAt: new Date().toISOString()
                });

                resolve({
                    orderId: paymentData.orderId,
                    status: 'completed',
                    transactionId,
                    message: 'Payment processed successfully'
                });
            } else {
                console.log(`Payment failed for order ${paymentData.orderId}`);
                reject(new Error('Payment processing failed'));
            }
        }, Math.random() * 2000 + 500); // 500-2500ms delay
    });
}

// RabbitMQ connection and message handling
async function connectRabbitMQ() {
    try {
        console.log('Connecting to RabbitMQ...');
        const connection = await amqp.connect(RABBITMQ_URL);
        const channel = await connection.createChannel();

        // Declare exchange and queue
        await channel.assertExchange(PAYMENTS_EXCHANGE, 'direct', { durable: true });
        await channel.assertQueue(PAYMENTS_QUEUE, { durable: true });
        await channel.bindQueue(PAYMENTS_QUEUE, PAYMENTS_EXCHANGE, 'payment.process');

        console.log(`PaymentsService listening on queue: ${PAYMENTS_QUEUE}`);

        // Set up consumer with prefetch
        await channel.prefetch(5);

        channel.consume(PAYMENTS_QUEUE, async (msg) => {
            if (msg !== null) {
                try {
                    const paymentData = JSON.parse(msg.content.toString());
                    console.log('Received payment request:', paymentData);

                    // Process payment
                    const result = await processPayment(paymentData);

                    // Send response back via reply queue if specified
                    if (msg.properties.replyTo) {
                        channel.sendToQueue(
                            msg.properties.replyTo,
                            Buffer.from(JSON.stringify(result)),
                            { correlationId: msg.properties.correlationId }
                        );
                    }

                    channel.ack(msg);
                } catch (error) {
                    console.error('Error processing payment:', error);
                    channel.nack(msg, false, false); // Don't requeue failed messages
                }
            }
        });

        // Handle connection close
        connection.on('close', () => {
            console.log('RabbitMQ connection closed, attempting to reconnect...');
            setTimeout(connectRabbitMQ, 5000);
        });

        connection.on('error', (error) => {
            console.error('RabbitMQ connection error:', error);
        });

    } catch (error) {
        console.error('Failed to connect to RabbitMQ:', error);
        console.log('Retrying connection in 5 seconds...');
        setTimeout(connectRabbitMQ, 5000);
    }
}

// REST API endpoints
app.get('/health', (req, res) => {
    res.json({
        status: 'healthy',
        service: 'payments-service',
        timestamp: new Date().toISOString(),
        processedPayments: processedPayments.size
    });
});

app.get('/payments/:orderId', (req, res) => {
    const orderId = parseInt(req.params.orderId);
    const payment = processedPayments.get(orderId);

    if (payment) {
        res.json(payment);
    } else {
        res.status(404).json({ error: 'Payment not found for order' });
    }
});

app.get('/payments', (req, res) => {
    const payments = Array.from(processedPayments.values());
    res.json({
        total: payments.length,
        payments: payments.slice(-10) // Return last 10 payments
    });
});

// Error handling middleware
app.use((error, req, res, next) => {
    console.error('Unhandled error:', error);
    res.status(500).json({
        error: 'Internal server error',
        message: error.message
    });
});

// Graceful shutdown
process.on('SIGINT', () => {
    console.log('Shutting down PaymentsService...');
    process.exit(0);
});

process.on('SIGTERM', () => {
    console.log('Shutting down PaymentsService...');
    process.exit(0);
});

// Start the service
async function startService() {
    try {
        await connectRabbitMQ();

        app.listen(PORT, () => {
            console.log(`PaymentsService running on port ${PORT}`);
            console.log(`Health check available at http://localhost:${PORT}/health`);
        });
    } catch (error) {
        console.error('Failed to start PaymentsService:', error);
        process.exit(1);
    }
}

startService();