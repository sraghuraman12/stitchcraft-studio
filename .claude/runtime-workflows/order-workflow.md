# Order Optimization Workflow

## Agent: order-optimizer

### Purpose
Calculate optimal pricing, suggest material allocations, and verify inventory availability for new orders.

### Trigger Conditions
- User clicks "Create New Order" or "Optimize Order"
- Order form submission with "Get AI Suggestions"
- Manual invocation via `/optimize-order <order_id>`
- API call from OrderController when pricing assistance requested

### Execution Steps

#### 1. Gather Order Requirements

**Input Parameters**:
- `customer_id`: Customer placing order
- `product_type`: Type of product (coozie, bowl_holder, costume_repair, etc.)
- `quantity`: Number of items
- `design_id`: (optional) Specific design requested
- `preferences`: (optional) Color preferences, size, custom requirements
- `target_price`: (optional) Customer's budget

#### 2. Query Customer History

```sql
-- Customer preferences and past orders
SELECT
    c.preferences,
    c.notes,
    COUNT(o.id) as total_orders,
    AVG(o.total_amount) as avg_order_value,
    GROUP_CONCAT(DISTINCT f.color) as favorite_colors,
    GROUP_CONCAT(DISTINCT oi.product_type) as past_products
FROM customers c
LEFT JOIN orders o ON c.id = o.customer_id
LEFT JOIN order_items oi ON o.id = oi.order_id
LEFT JOIN fabrics f ON oi.fabric_id = f.id
WHERE c.id = ?
GROUP BY c.id;
```

#### 3. Find Suitable Materials

```sql
-- Available fabrics matching preferences
SELECT
    id, name, color, type,
    quantity_yards, price_per_yard,
    (quantity_yards >= ? * 0.5) as sufficient_stock
FROM fabrics
WHERE quantity_yards > 0
AND (color LIKE ? OR type LIKE ? OR 1=1)  -- filter by preferences
ORDER BY
    CASE WHEN color = ? THEN 1 ELSE 2 END,  -- prefer requested color
    quantity_yards DESC;

-- Available threads
SELECT
    id, brand, color, type,
    quantity_spools, price_per_spool
FROM threads
WHERE quantity_spools > 0
AND (color LIKE ? OR 1=1)
ORDER BY quantity_spools DESC;
```

#### 4. Calculate Pricing

**Material Costs**:
```
fabric_cost = yards_needed * price_per_yard
thread_cost = estimated_spools * price_per_spool
supplies_cost = (buttons, zippers, etc.)
total_material_cost = fabric_cost + thread_cost + supplies_cost
```

**Labor Costs**:
```
Base labor rates by product type:
- coozie: 15 minutes = $7.50
- bowl_holder: 20 minutes = $10.00
- costume_repair: 30 minutes = $15.00
- custom_order: 45 minutes = $22.50

Complexity multipliers:
- simple: 1.0x
- medium: 1.5x
- complex: 2.0x
- custom_design: 2.5x

labor_cost = base_rate * complexity_multiplier * quantity
```

**Total Price**:
```
subtotal = total_material_cost + labor_cost
profit_margin = 30% (default) or customer tier discount
markup = subtotal * profit_margin
total_price = subtotal + markup
```

#### 5. Inventory Availability Check

```sql
-- Check if materials are available for this order
SELECT
    f.id,
    f.name,
    f.quantity_yards as available,
    ? as needed,
    CASE
        WHEN f.quantity_yards >= ? THEN 'Available'
        WHEN f.quantity_yards >= ? * 0.8 THEN 'Tight'
        ELSE 'Insufficient'
    END as status
FROM fabrics f
WHERE f.id = ?;
```

**Availability Statuses**:
- ✅ **Available**: Sufficient inventory (>100% needed)
- ⚠️ **Tight**: Borderline inventory (80-100% needed)
- ❌ **Insufficient**: Not enough inventory (<80% needed)
- 🔄 **Suggest Alternative**: Recommend similar fabric/thread

#### 6. Generate Recommendations

**Recommendation Structure**:
```
🛍️ Order Optimization for [Customer Name]

📦 ORDER DETAILS
- Product: [type] × [quantity]
- Design: [design name or "Custom"]
- Estimated Time: [X hours/days]

💝 RECOMMENDED MATERIALS
✨ Fabric Option 1: [name] in [color]
   - Need: [X] yards | Available: [Y] yards
   - Cost: $[X.XX]
   - Why: [Matches customer preferences / In stock / Great color match]

✨ Fabric Option 2: [alternative]
   [similar details]

🎨 Thread: [brand] in [color]
   - Cost: $[X.XX]

💰 PRICING BREAKDOWN
- Materials: $[XX.XX]
- Labor: $[XX.XX] ([X] hours @ $[rate]/hr)
- Subtotal: $[XX.XX]
- Markup (30%): $[XX.XX]
━━━━━━━━━━━━━━━━━━
TOTAL: $[XXX.XX]

📊 COMPARISON
- Customer's budget: $[target_price]
- Your price: $[total_price]
- Difference: [over/under] by $[X.XX]

✅ INVENTORY STATUS
[All materials available / Need to order X yards of fabric]

💡 SUGGESTIONS
- [Customer loves blue - this matches their past orders]
- [Consider bulk discount for 12+ items]
- [Fabric X is running low - suggest alternative if customer declines]
```

#### 7. Format Response

Return structured JSON:
```json
{
  "status": "success",
  "order_summary": {
    "customer_name": "Sarah Johnson",
    "product_type": "coozie",
    "quantity": 12,
    "estimated_hours": 3.0
  },
  "material_recommendations": [
    {
      "type": "fabric",
      "id": 5,
      "name": "Coral Cotton",
      "color": "Coral",
      "needed": 6.0,
      "available": 10.5,
      "cost": 42.00,
      "status": "available",
      "reason": "Matches customer's favorite color from past orders"
    }
  ],
  "pricing": {
    "materials": 55.00,
    "labor": 90.00,
    "subtotal": 145.00,
    "markup": 43.50,
    "total": 188.50
  },
  "inventory_check": {
    "all_available": true,
    "tight_items": [],
    "alternatives_needed": false
  },
  "suggestions": [
    "Customer typically orders in sets of 12 - perfect!",
    "Consider offering gift wrapping for +$5"
  ],
  "formatted_report": "🛍️ Order Optimization..."
}
```

### Error Handling

- **Customer not found**: Create generic recommendations without personalization
- **Insufficient inventory**: Always suggest 2-3 alternatives
- **Pricing below cost**: Warn and suggest minimum viable price
- **No matching design**: Suggest top 3 popular designs

### Success Criteria

- Pricing calculated with all components
- At least 1 material recommendation provided
- Inventory availability verified
- Customer preferences considered
- Formatted in Fresh & Girly style

### Integration Points

- **Order Form**: Auto-fill materials and price fields
- **Inventory**: Reserve materials when order created
- **Customer Profile**: Update preferences based on order
- **Dashboard**: Show pending orders awaiting optimization

### Example Invocation

```java
Map<String, Object> params = new HashMap<>();
params.put("customer_id", 3);
params.put("product_type", "coozie");
params.put("quantity", 24);
params.put("preferences", "team colors: blue and gold");

String prompt = String.format(
    "Optimize order for customer %d: %s × %d with preferences: %s",
    params.get("customer_id"),
    params.get("product_type"),
    params.get("quantity"),
    params.get("preferences")
);

AgentResult result = agentOrchestrator.runAgent("order-optimizer", prompt);
```

### Notes

- Always provide 2-3 material options for flexibility
- Consider lead time if materials need ordering
- Factor in rush fees for expedited orders
- Use past order data to predict material needs accurately
- Maintain 30% margin as default but allow override for special customers
