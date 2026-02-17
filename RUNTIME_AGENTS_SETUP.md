# Runtime AI Agents - Setup Guide

## Overview

This guide explains how to set up and use the runtime AI agents in StitchCraft Studio. The application includes 5 specialized agents that provide intelligent business operations.

## Quick Start

### 1. Get a Claude API Key

1. Go to https://console.anthropic.com/
2. Sign up or log in
3. Navigate to API Keys
4. Create a new API key
5. Copy the key (starts with `sk-ant-...`)

### 2. Configure the Application

Add your Claude API key as an environment variable:

```bash
# On macOS/Linux
export CLAUDE_API_KEY="sk-ant-your-key-here"

# On Windows (PowerShell)
$env:CLAUDE_API_KEY="sk-ant-your-key-here"

# On Windows (CMD)
set CLAUDE_API_KEY=sk-ant-your-key-here
```

**Alternative**: Add to `.env` file in project root:
```
CLAUDE_API_KEY=sk-ant-your-key-here
```

### 3. Start the Application

```bash
cd stitchcraft-studio
mvn spring-boot:run
```

The application will:
- Start on http://localhost:8080
- Load the Claude API client
- Enable all 5 agents
- Connect to the SQLite database via MCP (if running in Claude Code CLI)

### 4. Test the Agents

#### From the Dashboard:

1. Open http://localhost:8080
2. Click the **"✨ Sparkle with AI"** button
3. The inventory-manager agent will run and display results

#### From Quick Actions:

1. Click **"Generate Report"** button
2. The report-generator agent will create a business analytics report

### 5. Verify Agent Setup

Check agent status:
```bash
curl http://localhost:8080/api/agent-status
```

You should see:
```json
{
  "configured": true,
  "model": "claude-sonnet-4-5-20250929",
  "apiKeyPresent": true
}
```

## Agent Capabilities

### 1. Inventory Manager (`/api/agents/inventory-check`)

**What it does**:
- Checks fabric, thread, and supply inventory levels
- Identifies items below reorder threshold
- Calculates usage patterns
- Suggests reorder quantities and costs

**How to use**:
```javascript
// From JavaScript
fetch('/api/agents/inventory-check', { method: 'POST' })
  .then(r => r.json())
  .then(data => console.log(data));
```

**Example Response**:
```
🌸 Inventory Check - 2024-02-15

💝 CRITICAL ALERTS
- Coral Cotton | Coral | Current: 2.5 yards | Need: 5 yards | Est. Cost: $35.00

⚠️ LOW STOCK WARNINGS
- Navy Cotton running low (4 yards remaining)

✨ All other materials look gorgeous! 🌸
```

---

### 2. Order Optimizer (`/api/agents/optimize-order`)

**What it does**:
- Calculates optimal pricing for orders
- Suggests materials based on availability
- Checks customer preferences
- Estimates labor costs

**How to use**:
```javascript
fetch('/api/agents/optimize-order', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    customer_id: 3,
    product_type: 'coozie',
    quantity: 12
  })
});
```

**Example Response**:
```
🛍️ Order Optimization for Sarah Johnson

💝 RECOMMENDED MATERIALS
✨ Fabric: Coral Cotton (6 yards needed, 10 available)

💰 PRICING BREAKDOWN
- Materials: $42.00
- Labor: $90.00 (3 hours @ $30/hr)
- Markup (30%): $39.60
TOTAL: $171.60
```

---

### 3. Design Assistant (`/api/agents/suggest-design`)

**What it does**:
- Recommends designs based on customer history
- Suggests color combinations
- Matches designs to available materials
- Estimates material requirements

**How to use**:
```javascript
fetch('/api/agents/suggest-design', {
  method: 'POST',
  body: JSON.stringify({
    customer_id: 5,
    product_type: 'coozie',
    color_preference: 'blue and gold'
  })
});
```

---

### 4. Report Generator (`/api/agents/generate-report`)

**What it does**:
- Sales performance analysis
- Customer analytics
- Profitability reports
- Inventory turnover
- Trend identification

**How to use**:
```javascript
fetch('/api/agents/generate-report', {
  method: 'POST',
  body: JSON.stringify({
    report_type: 'full',
    start_date: '2024-01-01',
    end_date: '2024-01-31'
  })
});
```

---

### 5. Customer Insights (`/api/agents/customer-insights`)

**What it does**:
- Analyzes customer purchase history
- Calculates lifetime value
- Identifies favorite products and colors
- Suggests cross-sell opportunities

**How to use**:
```javascript
fetch('/api/agents/customer-insights', {
  method: 'POST',
  body: JSON.stringify({ customer_id: 3 })
});
```

## Development vs Production

### Development Mode (No API Key)

If you don't set `CLAUDE_API_KEY`, the application will:
- Use **mock responses** (realistic sample data)
- Still demonstrate agent functionality
- No API costs
- Perfect for testing UI/UX

Mock responses look like this:
```
🌸 Inventory Check - Mock Response

💝 CRITICAL ALERTS
- Coral Cotton | Current: 2.5 yards | Need: 5 yards
```

### Production Mode (API Key Set)

With `CLAUDE_API_KEY` configured:
- Real Claude API calls
- Intelligent, database-driven responses
- Dynamic analysis
- Costs ~$0.003 per agent call (very affordable!)

## MCP Integration

When running in **Claude Code CLI**, agents have enhanced capabilities:

### SQLite MCP Server
- Direct database queries
- Real-time data analysis
- Complex aggregations

### Filesystem MCP Server
- Read design files
- Write generated reports
- Access configuration

**Configuration**: `.claude/settings.json`

## Monitoring Agent Performance

### View Agent Logs

All agent executions are logged to the `agent_logs` table:

```sql
SELECT
    agent_type,
    operation,
    status,
    execution_time_ms,
    created_at
FROM agent_logs
ORDER BY created_at DESC
LIMIT 10;
```

### Check Application Logs

```bash
tail -f logs/stitchcraft-studio.log | grep "Agent"
```

You'll see:
```
2024-02-15 13:45:22 - Executing agent task: inventory - check_stock
2024-02-15 13:45:23 - Claude API response received: 324 tokens used
```

## Troubleshooting

### Problem: Agent returns mock response even with API key set

**Solution**:
```bash
# Verify environment variable is set
echo $CLAUDE_API_KEY

# Should print: sk-ant-...
# If empty, export it again and restart the app

export CLAUDE_API_KEY="sk-ant-your-key-here"
mvn spring-boot:run
```

---

### Problem: Agent execution fails with 401 Unauthorized

**Cause**: Invalid API key

**Solution**:
1. Verify your API key at https://console.anthropic.com/
2. Make sure key hasn't been revoked
3. Check for extra spaces in environment variable
4. Try regenerating the API key

---

### Problem: Agent takes very long time

**Cause**: Large database or complex query

**Solution**:
1. Check `execution_time_ms` in agent_logs table
2. If > 30 seconds, consider:
   - Adding database indexes
   - Limiting date ranges in reports
   - Caching results

---

### Problem: "No plugin found for prefix 'spring-boot'"

**Cause**: Running from wrong directory

**Solution**:
```bash
cd /path/to/stitchcraft-studio  # Project root
mvn spring-boot:run
```

---

### Problem: MCP servers not available

**Cause**: Not running in Claude Code CLI

**Solution**: MCP servers are only available when running inside Claude Code CLI. For standalone deployment:
- Agents will still work using direct JDBC database access
- No special setup needed
- MCP is an optional enhancement, not required

## Cost Estimation

Claude API pricing (as of Feb 2024):
- Sonnet 4.5: $3 per million input tokens, $15 per million output tokens

Typical agent costs per execution:
- Inventory check: ~500 tokens = $0.002
- Order optimization: ~800 tokens = $0.003
- Design suggestions: ~600 tokens = $0.0025
- Business report: ~1200 tokens = $0.005
- Customer insights: ~700 tokens = $0.003

**Example monthly costs**:
- 100 agent calls/day × 30 days = 3,000 calls/month
- Average 800 tokens per call = 2.4M tokens/month
- Estimated cost: **$10-15/month**

Very affordable for the intelligence provided!

## Best Practices

### 1. Cache Results

Agent responses are valid for several minutes:
```javascript
// Cache inventory check for 5 minutes
const cache = {};
function getCachedInventory() {
  if (cache.inventory && Date.now() - cache.inventoryTime < 300000) {
    return cache.inventory;
  }
  // Fetch new...
}
```

### 2. Run Agents Asynchronously

For long-running operations:
```java
@Async
public CompletableFuture<AgentResult> generateMonthlyReport() {
    return CompletableFuture.completedFuture(
        agentOrchestrator.executeTask(task)
    );
}
```

### 3. Monitor Token Usage

Track in `agent_logs`:
```sql
SELECT
    DATE(created_at) as date,
    COUNT(*) as calls,
    SUM(CASE WHEN status = 'completed' THEN 1 ELSE 0 END) as successful
FROM agent_logs
GROUP BY DATE(created_at)
ORDER BY date DESC;
```

### 4. Handle Errors Gracefully

Always show user-friendly error messages:
```javascript
.catch(error => {
  showError('AI is taking a coffee break ☕ Please try again!');
});
```

## Next Steps

1. **Try all agents**: Test each agent from the UI
2. **Review workflows**: Check `.claude/runtime-workflows/*.md`
3. **Customize prompts**: Edit `skills.md` to adjust agent behavior
4. **Add new agents**: Follow pattern in `agents.md`
5. **Monitor performance**: Watch `agent_logs` table

## Support

- **Documentation**: See `agents.md` for architecture details
- **Workflows**: Check `.claude/runtime-workflows/` for agent logic
- **Skills**: See `skills.md` for agent prompts
- **Claude API Docs**: https://docs.anthropic.com/claude/reference

---

**Ready to experience AI-powered business intelligence! 🌸✨**
