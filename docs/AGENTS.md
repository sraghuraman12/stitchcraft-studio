# StitchCraft Studio - Agent System Documentation

## Overview

StitchCraft Studio features a dual-layer multi-agent architecture:

1. **Build-Time Agents**: AI agents that constructed this application
2. **Runtime Agents**: AI agents embedded in the application for business operations

This document focuses on the **Runtime Agent System**.

## Architecture

```
┌─────────────────────────────────────────────┐
│           Web UI / API Client               │
└───────────────┬─────────────────────────────┘
                │
                ▼
┌─────────────────────────────────────────────┐
│          REST Controllers                    │
│   /api/agents/inventory/check-stock         │
│   /api/agents/order/calculate-price         │
│   /api/agents/design/suggest-fabrics        │
│   /api/agents/report/sales                  │
└───────────────┬─────────────────────────────┘
                │
                ▼
┌─────────────────────────────────────────────┐
│        Agent Orchestrator Service           │
│   - Route requests to appropriate agents    │
│   - Manage execution and logging            │
│   - Handle async workflows                  │
└───────────────┬─────────────────────────────┘
                │
        ┌───────┴────────┬──────────┬─────────┐
        ▼                ▼          ▼         ▼
   ┌─────────┐    ┌─────────┐ ┌─────────┐ ┌─────────┐
   │Inventory│    │  Order  │ │ Design  │ │ Report  │
   │  Agent  │    │  Agent  │ │  Agent  │ │  Agent  │
   └────┬────┘    └────┬────┘ └────┬────┘ └────┬────┘
        │              │           │           │
        └──────────────┴───────────┴───────────┘
                       │
                       ▼
              ┌──────────────────┐
              │  SQLite Database │
              │  - Agent Logs    │
              │  - Agent Handoffs│
              └──────────────────┘
```

## Runtime Agents

### 1. Inventory Agent

**Purpose**: Intelligent inventory management and monitoring

**Operations**:

- `check_stock`: Analyze inventory levels
  ```json
  Request: {}
  Response: {
    "lowStockItems": 5,
    "recommendations": "Reorder red fleece and black thread",
    "totalValue": 2450.75
  }
  ```

- `usage_analytics`: Analyze usage patterns
  ```json
  Response: {
    "topFabrics": "Red fleece, Navy cotton, White vinyl",
    "topThreads": "Black, White, Navy",
    "unusedItems": 3
  }
  ```

- `reorder_suggestions`: Generate reorder recommendations
  ```json
  Response: {
    "suggestions": {
      "red_fleece": "5 yards",
      "black_thread": "3 spools",
      "zippers_14in": "10 pieces"
    }
  }
  ```

**Triggers**:
- Manual: User clicks "Check Inventory" button
- Scheduled: Daily cron job (future enhancement)
- Event: After completing an order

### 2. Order Agent

**Purpose**: Intelligent order processing and pricing

**Operations**:

- `calculate_price`: Calculate intelligent pricing
  ```json
  Request: {
    "productType": "coozie",
    "quantity": 24
  }
  Response: {
    "materialCost": 192.00,
    "laborCost": 120.00,
    "complexityFactor": 1.2,
    "recommendedPrice": 374.40,
    "profit": 62.40
  }
  ```

- `generate_work_ticket`: Create detailed work instructions
  ```json
  Response: {
    "instructions": "1. Cut fabric to pattern\n2. Embroider design\n3. Sew edges\n4. Add zipper",
    "estimatedTime": "45 minutes",
    "requiredMaterials": "1 yard red fleece, black thread, 14\" zipper"
  }
  ```

- `check_materials`: Verify material availability
  ```json
  Response: {
    "available": true,
    "missingItems": {},
    "message": "All materials in stock"
  }
  ```

**Triggers**:
- REST API: `POST /api/agents/order/calculate-price`
- Manual: User submits order form

### 3. Design Agent

**Purpose**: Design assistance and fabric-design matching

**Operations**:

- `suggest_fabrics`: Recommend fabrics for a design
  ```json
  Request: {
    "designId": 1
  }
  Response: {
    "recommendations": "Red fleece or navy cotton work well with this design",
    "threadColors": "Black, navy, or white",
    "complexity": "medium"
  }
  ```

- `suggest_designs`: Recommend designs for an order
  ```json
  Response: {
    "matchingDesigns": "Sports team logo, Holiday snowflake, Custom monogram",
    "popularTrends": "Team-themed coozies are trending"
  }
  ```

- `preview_description`: Generate design preview
  ```json
  Response: {
    "description": "A vibrant red coozie with embroidered team logo in black thread",
    "estimatedAppeal": "High - team colors are popular"
  }
  ```

**Triggers**:
- REST API: `POST /api/agents/design/suggest-fabrics`
- Manual: User clicks "Get Suggestions" on order form

### 4. Report Agent

**Purpose**: Business intelligence and analytics

**Operations**:

- `sales_report`: Generate sales analytics
  ```json
  Response: {
    "totalRevenue": 1250.00,
    "totalOrders": 25,
    "averageOrderValue": 50.00,
    "topProducts": "Coozies (60%), Bowl holders (30%), Repairs (10%)"
  }
  ```

- `profitability_analysis`: Analyze profitability
  ```json
  Response: {
    "totalProfit": 425.50,
    "profitMargin": "34%",
    "mostProfitable": "Custom coozies",
    "recommendations": "Focus on coozie production"
  }
  ```

- `inventory_report`: Generate inventory reports
  ```json
  Response: {
    "totalItems": 145,
    "totalValue": 2450.75,
    "turnoverRate": "2.5 months",
    "obsoleteItems": 3
  }
  ```

**Triggers**:
- Scheduled: Weekly/monthly report generation
- Manual: User requests custom report

## Agent Orchestrator

The `AgentOrchestrator` service is the central coordinator for all agent operations.

**Key Methods**:

```java
public AgentResult executeTask(AgentTask task);
public Long executeTaskAsync(AgentTask task);
```

**Features**:
- Routes tasks to appropriate agents
- Logs all executions to database
- Handles errors gracefully
- Supports both sync and async execution

## Agent Execution Flow

### Synchronous Execution

1. Client sends request to REST endpoint
2. Controller creates `AgentTask` object
3. Orchestrator routes task to appropriate agent
4. Agent executes business logic
5. Result is logged to `agent_logs` table
6. Result is returned to client

### Asynchronous Execution

1. Client sends request to REST endpoint
2. Controller creates `AgentTask` object
3. Orchestrator creates `AgentHandoff` record
4. Returns handoff ID to client
5. Background process executes task
6. Client can poll for results using handoff ID

## Agent Logging

All agent executions are logged in the `agent_logs` table:

```sql
SELECT * FROM agent_logs
ORDER BY created_at DESC
LIMIT 10;
```

**Log Fields**:
- `agent_type`: Which agent executed
- `operation`: What operation was performed
- `input_params`: Input parameters (JSON)
- `output_result`: Output result (JSON)
- `status`: Execution status
- `execution_time_ms`: How long it took
- `error_message`: Error if failed

## Integration with Claude API (Future Enhancement)

For production deployment, the agent system can be enhanced to use real Claude API calls:

```java
@Service
public class ClaudeAgentExecutor {

    @Value("${claude.api.key}")
    private String apiKey;

    public AgentResult execute(AgentTask task) {
        // Call Claude API with task details
        ClaudeRequest request = ClaudeRequest.builder()
            .model("claude-3-opus-20240229")
            .messages(buildMessages(task))
            .build();

        ClaudeResponse response = claudeClient.sendRequest(request);
        return parseResponse(response);
    }
}
```

## Testing Agents

**Via UI**:
1. Login to application
2. Navigate to Dashboard
3. Click "Run Demo" button
4. View results in the UI

**Via API**:
```bash
curl -X POST http://localhost:8080/api/agents/inventory/check-stock \
  -H "Content-Type: application/json" \
  -d '{}'
```

**Via JavaScript**:
```javascript
fetch('/api/agents/inventory/check-stock', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' }
})
.then(response => response.json())
.then(result => console.log(result));
```

## Performance Considerations

- Agent operations are logged for auditing
- Use async execution for long-running tasks
- Consider caching frequently requested data
- Implement rate limiting for production
- Monitor execution times via `agent_logs` table

## Error Handling

Agents handle errors gracefully:

```java
try {
    AgentResult result = agentOrchestrator.executeTask(task);
} catch (AgentExecutionException e) {
    // Handle agent failure
    log.error("Agent execution failed", e);
    return AgentResult.error("Execution failed", e.getMessage());
}
```

## Future Enhancements

1. **Real Claude API Integration**: Connect to Claude API for true AI-powered agents
2. **Agent Chaining**: Allow agents to call other agents
3. **Learning**: Store successful patterns and improve recommendations
4. **Scheduled Execution**: Cron-based scheduled agent operations
5. **Webhooks**: Trigger agents via external events
6. **Multi-tenancy**: Support multiple businesses with isolated agent contexts
