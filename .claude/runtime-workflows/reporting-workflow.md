# Business Reporting Workflow

## Agent: report-generator

### Purpose
Generate comprehensive business analytics and insights for sales, inventory, customers, and profitability.

### Trigger Conditions
- User clicks "Generate Report" button on dashboard
- Manual invocation via `/generate-report [type] [timeframe]`
- Scheduled monthly reports (if cron configured)
- API call from ReportController

### Execution Steps

#### 1. Determine Report Parameters

**Input Parameters**:
- `report_type`: sales | inventory | customer | profit | full
- `start_date`: Beginning of analysis period (default: 30 days ago)
- `end_date`: End of analysis period (default: today)
- `comparison_period`: (optional) Compare to previous period
- `format`: summary | detailed | executive

#### 2. Query Business Metrics

**Sales Metrics**:
```sql
-- Total revenue by status
SELECT
    status,
    COUNT(*) as order_count,
    SUM(total_amount) as total_revenue,
    AVG(total_amount) as avg_order_value
FROM orders
WHERE order_date BETWEEN ? AND ?
GROUP BY status;

-- Revenue by product type
SELECT
    oi.product_type,
    COUNT(DISTINCT oi.order_id) as order_count,
    SUM(oi.quantity) as total_quantity,
    SUM(oi.quantity * oi.unit_price) as revenue,
    AVG(oi.unit_price) as avg_price
FROM order_items oi
JOIN orders o ON oi.order_id = o.id
WHERE o.order_date BETWEEN ? AND ?
GROUP BY oi.product_type
ORDER BY revenue DESC;

-- Daily revenue trend
SELECT
    DATE(order_date) as date,
    COUNT(*) as orders,
    SUM(total_amount) as revenue
FROM orders
WHERE order_date BETWEEN ? AND ?
GROUP BY DATE(order_date)
ORDER BY date;
```

**Customer Metrics**:
```sql
-- Top customers by revenue
SELECT
    c.id,
    c.first_name || ' ' || c.last_name as name,
    COUNT(o.id) as order_count,
    SUM(o.total_amount) as lifetime_value,
    AVG(o.total_amount) as avg_order,
    MAX(o.order_date) as last_order
FROM customers c
JOIN orders o ON c.id = o.customer_id
WHERE o.order_date BETWEEN ? AND ?
GROUP BY c.id
ORDER BY lifetime_value DESC
LIMIT 10;

-- New vs returning customers
SELECT
    CASE
        WHEN order_count = 1 THEN 'New'
        ELSE 'Returning'
    END as customer_type,
    COUNT(*) as count,
    SUM(total_spent) as revenue
FROM (
    SELECT
        c.id,
        COUNT(o.id) as order_count,
        SUM(o.total_amount) as total_spent
    FROM customers c
    JOIN orders o ON c.id = o.customer_id
    WHERE o.order_date BETWEEN ? AND ?
    GROUP BY c.id
);
```

**Inventory Metrics**:
```sql
-- Inventory turnover
SELECT
    'Fabrics' as category,
    SUM(quantity_yards * price_per_yard) as inventory_value,
    COUNT(*) as item_count,
    SUM(CASE WHEN quantity_yards < reorder_threshold THEN 1 ELSE 0 END) as low_stock_count
FROM fabrics
UNION ALL
SELECT
    'Threads',
    SUM(quantity_spools * price_per_spool),
    COUNT(*),
    SUM(CASE WHEN quantity_spools < reorder_threshold THEN 1 ELSE 0 END)
FROM threads
UNION ALL
SELECT
    'Supplies',
    SUM(quantity_units * price_per_unit),
    COUNT(*),
    SUM(CASE WHEN quantity_units < reorder_threshold THEN 1 ELSE 0 END)
FROM supplies;

-- Most used materials
SELECT
    f.name,
    f.color,
    COUNT(oi.id) as times_used,
    SUM(oi.quantity) as total_yards_used,
    f.quantity_yards as current_stock
FROM fabrics f
JOIN order_items oi ON f.id = oi.fabric_id
JOIN orders o ON oi.order_id = o.id
WHERE o.order_date BETWEEN ? AND ?
GROUP BY f.id
ORDER BY times_used DESC
LIMIT 10;
```

**Profitability Metrics**:
```sql
-- Profit margins by product type
SELECT
    oi.product_type,
    COUNT(DISTINCT oi.order_id) as orders,
    SUM(oi.quantity * oi.unit_price) as revenue,
    -- Estimate cost: fabric + thread + labor
    SUM(
        (oi.quantity * 0.25 * 7.00) + -- fabric est
        (oi.quantity * 0.05 * 3.50) + -- thread est
        (oi.quantity * 0.25 * 30.00)  -- labor est
    ) as estimated_cost,
    (SUM(oi.quantity * oi.unit_price) - SUM(...)) as estimated_profit,
    ROUND(
        (SUM(oi.quantity * oi.unit_price) - SUM(...)) /
        SUM(oi.quantity * oi.unit_price) * 100,
        2
    ) as margin_pct
FROM order_items oi
JOIN orders o ON oi.order_id = o.id
WHERE o.order_date BETWEEN ? AND ?
GROUP BY oi.product_type;
```

#### 3. Calculate Key Performance Indicators

**KPIs to Calculate**:
```
Total Revenue = SUM(orders.total_amount WHERE status IN ('completed', 'in_progress'))
Order Count = COUNT(orders WHERE status != 'cancelled')
Average Order Value = Total Revenue / Order Count
Total Customers = COUNT(DISTINCT customers)
New Customers = COUNT(customers WHERE first_order IN date_range)
Customer Retention Rate = (Returning Customers / Total Customers) * 100
Inventory Value = SUM(all materials * prices)
Top Product = Product type with highest revenue
Best Customer = Customer with highest lifetime value
Profit Margin = ((Revenue - Costs) / Revenue) * 100
```

#### 4. Identify Trends and Insights

**Trend Analysis**:
- **Growth Rate**: Compare current period to previous period
  ```
  growth_rate = ((current_revenue - previous_revenue) / previous_revenue) * 100
  ```

- **Seasonality**: Identify day-of-week or month patterns
  ```sql
  SELECT
      CASE CAST(strftime('%w', order_date) AS INTEGER)
          WHEN 0 THEN 'Sunday'
          WHEN 1 THEN 'Monday'
          -- etc.
      END as day_of_week,
      AVG(total_amount) as avg_revenue,
      COUNT(*) as order_count
  FROM orders
  WHERE order_date BETWEEN ? AND ?
  GROUP BY CAST(strftime('%w', order_date) AS INTEGER)
  ORDER BY avg_revenue DESC;
  ```

- **Product Mix**: Shifting preferences over time
- **Customer Behavior**: Average days between orders

**Insights to Highlight**:
- 🚀 Fastest growing product type
- 💰 Most profitable product type
- 🌟 Best performing day/week
- 👑 VIP customers (top 10%)
- ⚠️ Declining trends
- 💡 Opportunities (underutilized materials, seasonal promotions)

#### 5. Generate Report

**Report Structure** (Full Report):
```
📊 StitchCraft Studio Business Report
[Start Date] - [End Date]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✨ EXECUTIVE SUMMARY

Total Revenue: $[X,XXX.XX] ([+/-]X% vs last period)
Orders: [XXX] ([+/-]X% vs last period)
Average Order: $[XX.XX]
New Customers: [XX]
Profit Margin: [XX]%

[One-sentence highlight: "Best month ever!" or "Strong growth in custom orders"]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
💰 SALES PERFORMANCE

📦 Orders by Status:
- Completed: [XX] orders | $[X,XXX]
- In Progress: [XX] orders | $[X,XXX]
- Pending: [XX] orders | $[X,XXX]

🏆 Top Products:
1. [Product Type]: [XX] orders | $[X,XXX] ([X]% of revenue)
2. [Product Type]: [XX] orders | $[XXX]
3. [Product Type]: [XX] orders | $[XXX]

📈 Revenue Trend:
[ASCII chart or description of trend]
- Week 1: $[XXX]
- Week 2: $[XXX]
- Week 3: $[XXX]
- Week 4: $[XXX]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
💝 CUSTOMER INSIGHTS

👥 Customer Base:
- Total Customers: [XX]
- New This Period: [XX]
- Returning: [XX] ([X]% retention)

🌟 Top Customers:
1. [Name]: [X] orders | $[XXX] lifetime value
2. [Name]: [X] orders | $[XXX]
3. [Name]: [X] orders | $[XXX]

💡 Customer Behavior:
- Average time between orders: [X] days
- Most popular order day: [Day]
- Preferred products: [Product types]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📦 INVENTORY HEALTH

💰 Inventory Value: $[X,XXX]
⚠️ Low Stock Items: [X]
🔄 Turnover Rate: [X]x

🎨 Most Used Materials:
- Fabric: [Name/Color] ([X] orders)
- Thread: [Brand/Color] ([X] orders)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
💎 PROFITABILITY

Revenue: $[X,XXX]
Estimated Costs: $[X,XXX]
Profit: $[X,XXX] ([XX]% margin)

By Product Type:
- [Type]: [XX]% margin
- [Type]: [XX]% margin
- [Type]: [XX]% margin

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🚀 INSIGHTS & OPPORTUNITIES

✨ What's Working:
- [Product X] sales up [X]%
- [Customer segment] showing strong repeat business
- [Material Y] being used efficiently

⚠️ Areas to Watch:
- [Product Z] sales declining
- [X] customers haven't ordered in 60+ days
- [Material A] turnover is slow

💡 Recommendations:
- Focus marketing on [top product]
- Reach out to inactive customers
- Consider promotion for [slow product]
- Stock up on [high-demand material]
- Introduce [complementary product]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Keep up the gorgeous work! 🌸✨
```

#### 6. Format Response

Return structured JSON:
```json
{
  "status": "success",
  "report_metadata": {
    "type": "full",
    "start_date": "2024-01-01",
    "end_date": "2024-01-31",
    "generated_at": "2024-02-01T10:30:00Z"
  },
  "summary": {
    "total_revenue": 5420.50,
    "order_count": 48,
    "avg_order_value": 112.93,
    "new_customers": 8,
    "profit_margin": 32.5,
    "growth_vs_previous": 15.2
  },
  "sales": {...},
  "customers": {...},
  "inventory": {...},
  "profitability": {...},
  "insights": {
    "strengths": ["Custom orders up 25%", ...],
    "concerns": ["Bowl holder sales down 10%", ...],
    "recommendations": ["Promote holiday designs now", ...]
  },
  "formatted_report": "📊 StitchCraft Studio Business Report..."
}
```

### Error Handling

- **No data in period**: Generate report showing "No activity" with suggestions
- **Incomplete data**: Note missing information and provide partial analysis
- **Date range too large**: Warn about performance, suggest monthly reports
- **Division by zero**: Handle edge cases (e.g., no previous period data)

### Success Criteria

- All key metrics calculated
- Trends identified and explained
- Actionable insights provided
- Comparison to previous period (if requested)
- Formatted in Fresh & Girly style

### Integration Points

- **Dashboard**: Display summary cards
- **Email**: Send monthly reports automatically
- **PDF Export**: Generate downloadable reports
- **Charts**: Provide data for visualization libraries

### Example Invocation

```java
Map<String, Object> params = new HashMap<>();
params.put("report_type", "full");
params.put("start_date", "2024-01-01");
params.put("end_date", "2024-01-31");
params.put("comparison_period", "2023-12-01 to 2023-12-31");

String prompt = String.format(
    "Generate a %s business report from %s to %s, comparing to %s",
    params.get("report_type"),
    params.get("start_date"),
    params.get("end_date"),
    params.get("comparison_period")
);

AgentResult result = agentOrchestrator.runAgent("report-generator", prompt);
```

### Notes

- Cache report data for 1 hour to avoid repeated queries
- Allow drill-down into specific metrics (e.g., "show me details on top customer")
- Consider exporting to CSV/PDF for record-keeping
- Automate monthly reports via scheduled task
- Use encouraging language even for negative trends
- Always end with actionable recommendations
