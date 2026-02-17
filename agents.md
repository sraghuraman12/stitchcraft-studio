# StitchCraft Studio - Multi-Agent Architecture

## Overview

StitchCraft Studio implements a **dual-layer multi-agent architecture**:
- **Build-time agents**: Used during development to generate code (you're seeing this now!)
- **Runtime agents**: Embedded in the application to provide intelligent business logic

This document describes the runtime agent system that powers intelligent features in the application.

## Architecture Layers

```
┌─────────────────────────────────────────────────────────────┐
│                        User Interface                        │
│                 (Thymeleaf + Bootstrap + JS)                 │
└──────────────────────┬──────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                    Spring Controllers                        │
│       DashboardController │ OrderController │ etc.           │
└──────────────────────┬──────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                  AgentOrchestrator Service                   │
│                 (Agent Task Coordination)                    │
└──────────────────────┬──────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                    ClaudeApiClient                           │
│              (Claude API Integration Layer)                  │
└──────────────────────┬──────────────────────────────────────┘
                       │
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                  Claude API (Anthropic)                      │
│                    + MCP Servers                             │
│              (SQLite DB + Filesystem Access)                 │
└─────────────────────────────────────────────────────────────┘
```

## Agent Types

StitchCraft Studio includes 5 specialized runtime agents:

### 1. Inventory Manager (`inventory-manager`)
**Purpose**: Intelligent inventory monitoring and reorder recommendations

**Capabilities**:
- Real-time stock level monitoring
- Usage pattern analysis
- Reorder quantity calculations
- Material recommendations based on historical usage

**Workflow**: `.claude/runtime-workflows/inventory-workflow.md`

**Example Usage**:
```java
AgentTask task = AgentTask.builder()
    .agentType("inventory-manager")
    .operation("check_stock")
    .build();

AgentResult result = agentOrchestrator.executeTask(task);
```

---

### 2. Order Optimizer (`order-optimizer`)
**Purpose**: Intelligent pricing, material allocation, and order planning

**Capabilities**:
- Dynamic pricing calculations (materials + labor + markup)
- Material availability verification
- Customer preference analysis
- Alternative material suggestions

**Workflow**: `.claude/runtime-workflows/order-workflow.md`

**Example Usage**:
```java
Map<String, Object> params = new HashMap<>();
params.put("customer_id", 3);
params.put("product_type", "coozie");
params.put("quantity", 24);

AgentTask task = AgentTask.builder()
    .agentType("order-optimizer")
    .operation("optimize_order")
    .parameters(params)
    .build();

AgentResult result = agentOrchestrator.executeTask(task);
```

---

### 3. Design Assistant (`design-assistant`)
**Purpose**: Design recommendations and material matching

**Capabilities**:
- Personalized design suggestions based on customer history
- Color palette recommendations
- Material requirement estimation
- Design complexity analysis

**Workflow**: `.claude/runtime-workflows/design-workflow.md`

**Example Usage**:
```java
Map<String, Object> params = new HashMap<>();
params.put("customer_id", 5);
params.put("occasion", "team event");
params.put("color_preference", "blue and gold");

AgentTask task = AgentTask.builder()
    .agentType("design-assistant")
    .operation("suggest_designs")
    .parameters(params)
    .build();

AgentResult result = agentOrchestrator.executeTask(task);
```

---

### 4. Report Generator (`report-generator`)
**Purpose**: Business analytics and insights

**Capabilities**:
- Sales performance reports
- Profitability analysis
- Customer analytics
- Inventory turnover reports
- Trend identification

**Workflow**: `.claude/runtime-workflows/reporting-workflow.md`

**Example Usage**:
```java
Map<String, Object> params = new HashMap<>();
params.put("report_type", "full");
params.put("start_date", "2024-01-01");
params.put("end_date", "2024-01-31");

AgentTask task = AgentTask.builder()
    .agentType("report-generator")
    .operation("generate_report")
    .parameters(params)
    .build();

AgentResult result = agentOrchestrator.executeTask(task);
```

---

### 5. Customer Insights (`customer-insights`)
**Purpose**: Customer behavior analysis and personalization

**Capabilities**:
- Customer lifetime value calculation
- Purchase pattern analysis
- Cross-sell recommendations
- Retention risk assessment
- Personalization suggestions

**Workflow**: `.claude/runtime-workflows/customer-workflow.md`

**Example Usage**:
```java
Map<String, Object> params = new HashMap<>();
params.put("customer_id", 8);

AgentTask task = AgentTask.builder()
    .agentType("customer-insights")
    .operation("analyze_customer")
    .parameters(params)
    .build();

AgentResult result = agentOrchestrator.executeTask(task);
```

## How It Works

### 1. Agent Invocation Flow

```
User Action (UI Button Click)
    ↓
Controller receives request
    ↓
Controller calls AgentOrchestrator.executeTask()
    ↓
AgentOrchestrator creates AgentLog (database tracking)
    ↓
AgentOrchestrator calls ClaudeApiClient.executeAgent()
    ↓
ClaudeApiClient formats request with:
    - System prompt (from skills.md)
    - User prompt (from workflow)
    - MCP tools (SQLite + Filesystem)
    ↓
Claude API executes agent with database access
    ↓
Agent queries database, analyzes data, generates insights
    ↓
Claude API returns formatted response
    ↓
ClaudeApiClient parses JSON response
    ↓
AgentOrchestrator updates AgentLog with result
    ↓
Controller formats result for UI
    ↓
User sees formatted report in Fresh & Girly style
```

### 2. MCP Integration

Agents have access to two MCP servers (configured in `.claude/settings.json`):

**SQLite Server**:
- Direct database queries
- Schema inspection
- Read/write access to all tables

**Filesystem Server**:
- Read uploaded designs
- Write generated reports
- Access configuration files

### 3. Agent Prompts

Each agent has:
- **Base prompt** defined in `skills.md`
- **Workflow instructions** in `.claude/runtime-workflows/*.md`
- **Dynamic context** passed via parameters

Example combined prompt for inventory-manager:
```
[System from skills.md]
You are the Inventory Manager for StitchCraft Studio...

[Workflow from inventory-workflow.md]
1. Query current inventory levels...
2. Calculate usage patterns...
3. Generate reorder recommendations...

[User request]
Check all inventory and identify low stock items
```

## Configuration

### Environment Variables

```bash
# Required for Claude API integration
export CLAUDE_API_KEY="sk-ant-..."

# Optional configuration
export AGENT_ENABLED=true
export AGENT_CACHE_RESULTS_SECONDS=300
export AGENT_MAX_CONCURRENT_AGENTS=5
```

### Application Properties

See `src/main/resources/application.properties`:
```properties
claude.api.key=${CLAUDE_API_KEY:}
claude.api.model=claude-sonnet-4-5-20250929
claude.api.max-tokens=4096
agent.enabled=true
```

### MCP Server Setup

MCP servers are configured in `.claude/settings.json` and automatically available when running in Claude Code CLI environment.

For production deployment, you may need to:
1. Install MCP server packages: `npm install -g @modelcontextprotocol/server-sqlite`
2. Configure server endpoints in application properties
3. Handle authentication/authorization for MCP access

## Database Schema

Agents have access to all database tables:

- `customers` - Customer profiles and preferences
- `orders` - Order records
- `order_items` - Line items with product/material details
- `fabrics` - Fabric inventory
- `threads` - Thread inventory
- `supplies` - General supplies
- `designs` - Design library
- `agent_logs` - Agent execution history
- `agent_handoffs` - Async agent tasks

See `database/schema.sql` for complete schema.

## Usage Examples

### Dashboard "Sparkle with AI" Button

```javascript
// dashboard.js
function checkInventory() {
    fetch('/api/agents/inventory-check', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' }
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById('agentResults').style.display = 'block';
        document.getElementById('agentOutput').textContent = data.formatted_report;
    });
}
```

```java
// DashboardController.java
@PostMapping("/api/agents/inventory-check")
@ResponseBody
public AgentResult checkInventory() {
    AgentTask task = AgentTask.builder()
        .agentType("inventory-manager")
        .operation("check_stock")
        .build();

    return agentOrchestrator.executeTask(task);
}
```

### Order Form "Get AI Suggestions"

```java
@PostMapping("/orders/optimize")
@ResponseBody
public AgentResult optimizeOrder(@RequestBody OrderRequest request) {
    Map<String, Object> params = new HashMap<>();
    params.put("customer_id", request.getCustomerId());
    params.put("product_type", request.getProductType());
    params.put("quantity", request.getQuantity());

    AgentTask task = AgentTask.builder()
        .agentType("order-optimizer")
        .operation("optimize_order")
        .parameters(params)
        .build();

    return agentOrchestrator.executeTask(task);
}
```

## Agent Response Format

All agents return `AgentResult`:

```java
public class AgentResult {
    private boolean success;
    private String message;
    private Map<String, Object> data;
    private String error;
    private Long executionTimeMs;
    private String formattedReport; // Fresh & Girly formatted text
}
```

Example response:
```json
{
  "success": true,
  "message": "Inventory analysis complete",
  "data": {
    "critical_count": 2,
    "warning_count": 3,
    "estimated_reorder_cost": 125.50
  },
  "formattedReport": "🌸 Inventory Check...",
  "executionTimeMs": 1250
}
```

## Development vs Production

### Development Mode (No API Key)

When `CLAUDE_API_KEY` is not set, ClaudeApiClient uses mock responses:
- Enables testing without API costs
- Returns realistic sample data
- Maintains Fresh & Girly formatting

### Production Mode (API Key Set)

With `CLAUDE_API_KEY` configured:
- Real Claude API calls
- Dynamic, intelligent responses
- Database-driven insights
- Full MCP integration

## Monitoring and Logging

Agent executions are logged to:

1. **Database** (`agent_logs` table):
   - Agent type and operation
   - Input parameters
   - Output results
   - Execution time
   - Success/failure status

2. **Application Logs** (`logs/stitchcraft-studio.log`):
   - API call details
   - Error stack traces
   - Performance metrics

3. **Dashboard** (Future):
   - Agent performance dashboard
   - Success rate tracking
   - Popular agent operations

## Extending the System

### Adding a New Agent

1. **Define agent in `skills.md`**:
   ```markdown
   ### new-agent-name
   **Description**: What this agent does
   **Trigger**: When to invoke
   **Capabilities**: List of capabilities
   **Prompt**: Full system prompt
   ```

2. **Create workflow in `.claude/runtime-workflows/new-agent-workflow.md`**:
   - Execution steps
   - SQL queries
   - Response format

3. **Add operation to AgentOrchestrator** (optional):
   ```java
   case "new-agent" -> executeNewAgent(task);
   ```

4. **Create UI trigger**:
   - Add button to relevant page
   - Wire to controller endpoint
   - Display formatted result

## Best Practices

1. **Use appropriate agent for task**:
   - Don't use report-generator for simple queries
   - Use specialized agents for their domain

2. **Cache results when possible**:
   - Inventory checks valid for 5+ minutes
   - Reports valid for hours
   - Customer insights valid until new order

3. **Handle errors gracefully**:
   - Show friendly error messages
   - Provide fallback options
   - Log errors for debugging

4. **Monitor costs**:
   - Claude API charges per token
   - Cache frequent queries
   - Use mock mode in development

5. **Maintain Fresh & Girly style**:
   - All agent responses use feminine language
   - Include emojis and encouraging messages
   - Format with visual hierarchy

## Security Considerations

1. **API Key Protection**:
   - Never commit API key to Git
   - Use environment variables
   - Rotate keys periodically

2. **Database Access**:
   - Agents have full DB access via MCP
   - Validate agent operations
   - Log all modifications

3. **User Authorization**:
   - Verify user permissions before agent execution
   - Some agents (reports, customer insights) may need admin role

4. **Input Validation**:
   - Sanitize all user inputs passed to agents
   - Validate parameters before execution

## Troubleshooting

### Agent returns mock response when API key is set
- Check environment variable: `echo $CLAUDE_API_KEY`
- Verify in application.properties: `claude.api.key=${CLAUDE_API_KEY:}`
- Restart application after setting env var

### Agent execution fails with error
- Check `agent_logs` table for error details
- Review application logs: `tail -f logs/stitchcraft-studio.log`
- Verify MCP servers are configured

### Slow agent responses
- Check API token usage (may be hitting rate limits)
- Enable response caching
- Reduce `claude.api.max-tokens` if responses are too long

## Future Enhancements

- **Agent Chaining**: One agent triggers another (e.g., inventory → order optimization)
- **Proactive Agents**: Scheduled background agents (nightly inventory check)
- **Conversational UI**: Chat interface for multi-turn agent interactions
- **Agent Learning**: Store successful patterns for future reference
- **Custom Workflows**: User-configurable agent workflows

## Resources

- **Claude API Docs**: https://docs.anthropic.com/claude/reference
- **MCP Protocol**: https://modelcontextprotocol.io/
- **Skills Definition**: `skills.md`
- **Workflow Templates**: `.claude/runtime-workflows/*.md`
- **Implementation Plan**: `IMPLEMENTATION_PLAN.md`

---

**Built with 💖 for StitchCraft Studio - Where AI meets creativity! 🌸✨**
