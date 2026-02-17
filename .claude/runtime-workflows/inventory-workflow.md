# Inventory Management Workflow

## Agent: inventory-manager

### Purpose
Monitor and manage fabric, thread, and supply inventory levels to prevent stockouts and optimize ordering.

### Trigger Conditions
- User clicks "Check Inventory" button on dashboard
- User invokes `/inventory-check` command
- Scheduled nightly inventory check (if cron configured)
- Manual API call from AgentOrchestrator

### Execution Steps

#### 1. Query Current Inventory
```sql
-- Fabrics below threshold
SELECT id, name, color, type, quantity_yards, reorder_threshold, price_per_yard
FROM fabrics
WHERE quantity_yards < reorder_threshold
ORDER BY (reorder_threshold - quantity_yards) DESC;

-- Threads below threshold
SELECT id, brand, color, type, quantity_spools, reorder_threshold, price_per_spool
FROM threads
WHERE quantity_spools < reorder_threshold
ORDER BY (reorder_threshold - quantity_spools) DESC;

-- Supplies below threshold
SELECT id, name, category, quantity_units, unit_type, reorder_threshold, price_per_unit
FROM supplies
WHERE quantity_units < reorder_threshold
ORDER BY (reorder_threshold - quantity_units) DESC;
```

#### 2. Calculate Usage Patterns
```sql
-- Fabric usage in last 30 days
SELECT
    oi.fabric_id,
    f.name,
    f.color,
    SUM(oi.quantity) as yards_used,
    AVG(oi.quantity) as avg_per_order
FROM order_items oi
JOIN fabrics f ON oi.fabric_id = f.id
JOIN orders o ON oi.order_id = o.id
WHERE o.order_date >= date('now', '-30 days')
GROUP BY oi.fabric_id
ORDER BY yards_used DESC;

-- Thread usage in last 30 days
SELECT
    oi.thread_id,
    t.brand,
    t.color,
    COUNT(*) as times_used,
    SUM(CASE WHEN oi.quantity > 0 THEN 1 ELSE 0 END) as order_count
FROM order_items oi
JOIN threads t ON oi.thread_id = t.id
JOIN orders o ON oi.order_id = o.id
WHERE o.order_date >= date('now', '-30 days')
GROUP BY oi.thread_id
ORDER BY times_used DESC;
```

#### 3. Generate Reorder Recommendations

For each low-stock item:
- **Severity**: `(reorder_threshold - current_qty) / reorder_threshold * 100`
  - Critical: > 75% below threshold
  - Warning: 25-75% below threshold
  - Watch: < 25% below threshold

- **Suggested Order Quantity**:
  - Base: `reorder_threshold * 2` (to reach safety stock)
  - Adjust: Add average monthly usage if high-velocity item
  - Formula: `max(reorder_threshold * 2, avg_monthly_usage * 1.5)`

#### 4. Format Report

**Report Structure**:
```
🌸 Inventory Check - [Date]

💝 CRITICAL ALERTS
[List items > 75% below threshold]
- Fabric Name | Color | Current: X yards | Need: Y yards | Est. Cost: $Z

⚠️ LOW STOCK WARNINGS
[List items 25-75% below threshold]

👀 WATCH LIST
[List items < 25% below threshold]

📊 USAGE INSIGHTS
- Most used fabric this month: [name]
- Most used thread: [brand/color]
- Fast-moving supplies: [list]

💰 RECOMMENDED ORDERS
Total estimated cost: $XXX.XX

✨ All good, love! Everything else is blooming! 🌸
```

### Response Format

Return JSON to AgentOrchestrator:
```json
{
  "status": "success",
  "summary": {
    "critical_count": 3,
    "warning_count": 5,
    "watch_count": 2,
    "estimated_reorder_cost": 450.50
  },
  "critical_items": [...],
  "warnings": [...],
  "watch_list": [...],
  "recommendations": "Prioritize ordering Coral Cotton and Gold Thread...",
  "formatted_report": "🌸 Inventory Check - ..."
}
```

### Error Handling

- **Database unavailable**: Return cached report from last check + warning
- **Empty inventory**: Flag as critical error, suggest initial stock
- **Query timeout**: Return partial results with note about incomplete data

### Success Criteria

- All inventory levels checked
- Usage patterns analyzed
- Prioritized reorder list generated
- Cost estimates provided
- Report formatted in Fresh & Girly style

### Integration Points

- **Dashboard**: Display critical count as badge on Inventory card
- **Email**: Optional email to owner if critical items found
- **Order System**: Link directly to supplier ordering (future feature)

### Example Invocation

```java
String prompt = "Check all inventory levels and generate a reorder report";
AgentResult result = agentOrchestrator.runAgent("inventory-manager", prompt);
// result.formatted_report displayed in UI
```

### Notes

- Run nightly to catch issues before they impact orders
- Consider seasonal patterns (e.g., holiday rush)
- Cross-reference with pending orders to anticipate needs
- Use feminine, encouraging language even for bad news
