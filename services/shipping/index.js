const amqp = require('amqplib');
const express = require('express');
const app = express();

// Middleware
app.use(express.json());

// Configuration
const PORT = process.env.PORT || 3003;
const RABBITMQ_URL = process.env.RABBITMQ_URL || 'amqp://localhost';
const SHIPPING_QUEUE = 'shipping_queue';
const SHIPPING_EXCHANGE = 'shipping_exchange';

// In-memory storage for shipments (in production, use database)
const shipments = new Map();

// Shipping processing function
async function processShipping(shippingData) {
    console.log(`Processing shipping for order ${shippingData.orderId}, destination: ${shippingData.shippingAddress}`);

    return new Promise((resolve, reject) => {
        // Simulate shipping processing time
        setTimeout(() => {
            // Simulate 98% success rate
            const success = Math.random() > 0.02;

            if (success) {
                const trackingNumber = `TRK_${Date.now()}_${shippingData.orderId}`;
                const estimatedDelivery = new Date();
                estimatedDelivery.setDate(estimatedDelivery.getDate() + Math.floor(Math.random() * 7) + 2); // 2-9 days

                console.log(`Shipping arranged for order ${shippingData.orderId}, tracking: ${trackingNumber}`);

                // Store shipment
                shipments.set(shippingData.orderId, {
                    ...shippingData,
                    trackingNumber,
                    status: 'shipped',
                    estimatedDelivery: estimatedDelivery.toISOString(),
                    shippedAt: new Date().toISOString(),
                    carrier: 'GlobalBooks Express'
                });

                resolve({
                    orderId: shippingData.orderId,
                    status: 'shipped',
                    trackingNumber,
                    estimatedDelivery: estimatedDelivery.toISOString(),
                    carrier: 'GlobalBooks Express',
                    message: 'Shipping arranged successfully'
                });
            } else {
                console.log(`Shipping failed for order ${shippingData.orderId}`);
                reject(new Error('Shipping arrangement failed'));
            }
        }, Math.random() * 3000 + 1000); // 1000-4000ms delay
    });
}

// RabbitMQ connection and message handling
async function connectRabbitMQ() {
    try {
        console.log('Connecting to RabbitMQ...');
        const connection = await amqp.connect(RABBITMQ_URL);
        const channel = await connection.createChannel();

        // Declare exchange and queue
        await channel.assertExchange(SHIPPING_EXCHANGE, 'direct', { durable: true });
        await channel.assertQueue(SHIPPING_QUEUE, { durable: true });
        await channel.bindQueue(SHIPPING_QUEUE, SHIPPING_EXCHANGE, 'shipping.process');

        console.log(`ShippingService listening on queue: ${SHIPPING_QUEUE}`);

        // Set up consumer with prefetch
        await channel.prefetch(5);

        channel.consume(SHIPPING_QUEUE, async (msg) => {
            if (msg !== null) {
                try {
                    const shippingData = JSON.parse(msg.content.toString());
                    console.log('Received shipping request:', shippingData);

                    // Process shipping
                    const result = await processShipping(shippingData);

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
                    console.error('Error processing shipping:', error);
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
        service: 'shipping-service',
        timestamp: new Date().toISOString(),
        activeShipments: shipments.size
    });
});

app.get('/shipments/:orderId', (req, res) => {
    const orderId = parseInt(req.params.orderId);
    const shipment = shipments.get(orderId);

    if (shipment) {
        res.json(shipment);
    } else {
        res.status(404).json({ error: 'Shipment not found for order' });
    }
});

app.get('/shipments', (req, res) => {
    const shipmentList = Array.from(shipments.values());
    res.json({
        total: shipmentList.length,
        shipments: shipmentList.slice(-10) // Return last 10 shipments
    });
});

app.get('/tracking/:trackingNumber', (req, res) => {
    const trackingNumber = req.params.trackingNumber;
    const shipment = Array.from(shipments.values()).find(s => s.trackingNumber === trackingNumber);

    if (shipment) {
        // Mock tracking updates
        const statusOptions = ['shipped', 'in_transit', 'out_for_delivery', 'delivered'];
        const randomStatus = statusOptions[Math.floor(Math.random() * statusOptions.length)];

        res.json({
            ...shipment,
            currentStatus: randomStatus,
            lastUpdated: new Date().toISOString()
        });
    } else {
        res.status(404).json({ error: 'Tracking number not found' });
    }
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
    console.log('Shutting down ShippingService...');
    process.exit(0);
});

process.on('SIGTERM', () => {
    console.log('Shutting down ShippingService...');
    process.exit(0);
});

// Start the service
async function startService() {
    try {
        await connectRabbitMQ();

        app.listen(PORT, () => {
            console.log(`ShippingService running on port ${PORT}`);
            console.log(`Health check available at http://localhost:${PORT}/health`);
        });
    } catch (error) {
        console.error('Failed to start ShippingService:', error);
        process.exit(1);
    }
}

startService();