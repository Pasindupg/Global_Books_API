# OrdersService REST API Design (Task 7)

## Endpoints
- **POST /orders**: Create a new order.
- **GET /orders/{id}**: Retrieve an order by ID.

## Sample JSON Request (POST /orders)
```json
{
  "customerId": 123,
  "bookId": 1,
  "quantity": 2
}
```

## Sample JSON Response (POST /orders)
```json
{
  "orderId": 456,
  "status": "created",
  "totalPrice": 59.98
}
```

## Sample JSON Response (GET /orders/{id})
```json
{
  "orderId": 456,
  "customerId": 123,
  "bookId": 1,
  "quantity": 2,
  "status": "created",
  "totalPrice": 59.98
}
```

## JSON Schema for Order Creation
```json
{
  "$schema": "http://json-schema.org/draft-07/schema#",
  "type": "object",
  "properties": {
    "customerId": {
      "type": "integer",
      "minimum": 1
    },
    "bookId": {
      "type": "integer",
      "minimum": 1
    },
    "quantity": {
      "type": "integer",
      "minimum": 1
    }
  },
  "required": ["customerId", "bookId", "quantity"]
}
```

## Explanation for Viva
The REST API uses standard HTTP methods for CRUD operations, with JSON for lightweight data exchange suitable for modern clients. The schema ensures data validation, promoting reliability in the SOA ecosystem.