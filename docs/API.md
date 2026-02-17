# StitchCraft Studio - API Documentation

## REST API Endpoints

### Authentication

All endpoints except `/login` require authentication.

**Login**
```
GET /login
POST /login
  - username: string
  - password: string
```

### Dashboard

**Get Dashboard Summary**
```
GET /
Returns: Dashboard view with summary statistics
```

### Inventory Management

**Fabrics**
```
GET /inventory/fabrics
  Returns: List of all fabrics with inventory levels

POST /inventory/fabrics
  Body: {
    "name": "string",
    "type": "string",
    "color": "string",
    "quantityYards": number,
    "costPerYard": number,
    "location": "string"
  }
  Returns: Created fabric object

GET /inventory/fabrics/{id}
  Returns: Fabric details

DELETE /inventory/fabrics/{id}
  Returns: 200 OK

GET /inventory/api/fabrics
  Returns: JSON array of all fabrics
```

**Threads**
```
GET /inventory/threads
  Returns: List of all threads

POST /inventory/threads
  Body: {
    "brand": "string",
    "colorCode": "string",
    "colorName": "string",
    "quantitySpools": number,
    "spoolSize": "string",
    "location": "string"
  }
  Returns: Created thread object

GET /inventory/api/threads
  Returns: JSON array of all threads
```

**Supplies**
```
GET /inventory/supplies
  Returns: List of all supplies

POST /inventory/supplies
  Body: {
    "name": "string",
    "category": "string",
    "quantity": number,
    "unit": "string",
    "costPerUnit": number
  }
  Returns: Created supply object
```

### Order Management

**Orders**
```
GET /orders
  Returns: List of all orders

GET /orders/create
  Returns: Order creation form

POST /orders
  Body: {
    "customerId": number,
    "orderDate": "date",
    "dueDate": "date",
    "productType": "string",
    "quantity": number,
    "customization": "string",
    "status": "string"
  }
  Returns: Created order object

GET /orders/{id}
  Returns: Order details

GET /orders/api/all
  Returns: JSON array of all orders

GET /orders/api/status/{status}
  Returns: JSON array of orders with specified status
```

### Design Management

**Designs**
```
GET /designs
  Returns: Design library view

GET /designs/upload
  Returns: Design upload form

POST /designs
  Body: {
    "name": "string",
    "category": "string",
    "complexity": "string",
    "estimatedTimeMinutes": number
  }
  Returns: Created design object

GET /designs/api/all
  Returns: JSON array of all designs

GET /designs/api/category/{category}
  Returns: JSON array of designs in category
```

### Agent Operations

**Execute Agent Task**
```
POST /api/agents/execute
  Body: {
    "agentType": "string",  // inventory, order, design, report
    "operation": "string",
    "parameters": {}
  }
  Returns: {
    "success": boolean,
    "message": "string",
    "data": {},
    "executionTimeMs": number
  }
```

**Inventory Agent**
```
POST /api/agents/inventory/check-stock
  Returns: {
    "success": true,
    "message": "Inventory analysis complete",
    "data": {
      "lowStockItems": number,
      "recommendations": "string",
      "totalValue": number
    }
  }
```

**Order Agent**
```
POST /api/agents/order/calculate-price
  Body: {
    "parameters": {
      "productType": "string",
      "quantity": number
    }
  }
  Returns: {
    "success": true,
    "message": "Order processing complete",
    "data": {
      "materialCost": number,
      "laborCost": number,
      "recommendedPrice": number,
      "profit": number
    }
  }
```

**Design Agent**
```
POST /api/agents/design/suggest-fabrics
  Body: {
    "parameters": {
      "designId": number
    }
  }
  Returns: {
    "success": true,
    "message": "Design analysis complete",
    "data": {
      "recommendations": "string",
      "threadColors": "string",
      "complexity": "string"
    }
  }
```

**Report Agent**
```
POST /api/agents/report/sales
  Returns: {
    "success": true,
    "message": "Report generated successfully",
    "data": {
      "totalRevenue": number,
      "totalOrders": number,
      "averageOrderValue": number,
      "topProducts": "string"
    }
  }
```

## Error Responses

All endpoints return standard HTTP status codes:

- `200 OK` - Success
- `201 Created` - Resource created
- `400 Bad Request` - Invalid input
- `401 Unauthorized` - Authentication required
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

Error response format:
```json
{
  "error": "Error message",
  "status": 400,
  "timestamp": "2024-02-15T10:30:00"
}
```

## Agent Result Format

All agent operations return a consistent result format:

```json
{
  "success": boolean,
  "message": "string",
  "data": {
    // Operation-specific data
  },
  "error": "string (only if success=false)",
  "executionTimeMs": number
}
```

## Rate Limiting

Currently, there are no rate limits. For production deployment, consider implementing rate limiting for agent operations.

## Authentication

The API uses Spring Security with session-based authentication. For API access, you can:

1. Login via `/login` endpoint
2. Use the session cookie for subsequent requests
3. For production, implement token-based authentication (JWT)
