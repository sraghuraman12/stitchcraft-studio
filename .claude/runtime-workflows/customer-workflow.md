# Customer Insights Workflow

## Agent: customer-insights

### Purpose
Analyze individual customer behavior, preferences, and value to enable personalized service and identify growth opportunities.

### Trigger Conditions
- User clicks on customer name in orders/customers list
- Customer profile page loads
- Manual invocation via `/customer-insights <customer_id>`
- API call from CustomerController

### Execution Steps

#### 1. Gather Customer Data

**Input Parameters**:
- `customer_id`: ID of customer to analyze
- `include_recommendations`: Boolean to include cross-sell suggestions
- `depth`: quick | detailed | comprehensive

#### 2. Query Customer History

**Basic Profile**:
```sql
SELECT
    id,
    first_name,
    last_name,
    email,
    phone,
    preferences,
    notes,
    customer_type,
    created_at
FROM customers
WHERE id = ?;
```

**Order History**:
```sql
SELECT
    o.id,
    o.order_date,
    o.status,
    o.total_amount,
    o.notes,
    COUNT(oi.id) as item_count,
    GROUP_CONCAT(DISTINCT oi.product_type) as product_types
FROM orders o
LEFT JOIN order_items oi ON o.id = oi.order_id
WHERE o.customer_id = ?
GROUP BY o.id
ORDER BY o.order_date DESC;
```

**Product Preferences**:
```sql
-- Most ordered product types
SELECT
    oi.product_type,
    COUNT(*) as order_count,
    SUM(oi.quantity) as total_quantity,
    AVG(oi.unit_price) as avg_price,
    SUM(oi.quantity * oi.unit_price) as total_spent
FROM order_items oi
JOIN orders o ON oi.order_id = o.id
WHERE o.customer_id = ?
GROUP BY oi.product_type
ORDER BY total_spent DESC;
```

**Color/Fabric Preferences**:
```sql
SELECT
    f.color,
    f.type,
    COUNT(*) as times_used,
    SUM(oi.quantity) as total_yards,
    GROUP_CONCAT(DISTINCT oi.product_type) as used_for
FROM fabrics f
JOIN order_items oi ON f.id = oi.fabric_id
JOIN orders o ON oi.order_id = o.id
WHERE o.customer_id = ?
GROUP BY f.color, f.type
ORDER BY times_used DESC;
```

**Design Preferences**:
```sql
SELECT
    d.id,
    d.name,
    d.style,
    d.complexity,
    COUNT(*) as times_ordered,
    MAX(o.order_date) as last_ordered
FROM designs d
JOIN order_items oi ON d.id = oi.design_id
JOIN orders o ON oi.order_id = o.id
WHERE o.customer_id = ?
GROUP BY d.id
ORDER BY times_ordered DESC;
```

#### 3. Calculate Customer Metrics

**Lifetime Value (LTV)**:
```sql
SELECT
    COUNT(o.id) as total_orders,
    SUM(o.total_amount) as lifetime_value,
    AVG(o.total_amount) as avg_order_value,
    MIN(o.order_date) as first_order,
    MAX(o.order_date) as last_order,
    CAST(julianday(MAX(o.order_date)) - julianday(MIN(o.order_date)) AS INTEGER) as customer_lifetime_days
FROM orders o
WHERE o.customer_id = ?
AND o.status != 'cancelled';
```

**Order Frequency**:
```
avg_days_between_orders = customer_lifetime_days / (total_orders - 1)
orders_per_month = total_orders / (customer_lifetime_days / 30)
```

**Customer Tier** (based on LTV):
- 🌸 **Budding**: < $100 lifetime value
- 🌺 **Blooming**: $100-$500
- 🌷 **Flourishing**: $500-$1000
- 👑 **VIP Blossom**: > $1000

**Recency** (days since last order):
- ✅ **Active**: < 30 days
- 👋 **Recent**: 30-60 days
- ⚠️ **Cooling**: 60-90 days
- ❄️ **At Risk**: > 90 days

#### 4. Identify Patterns and Preferences

**Pattern Detection**:
```javascript
// Pseudo-code for pattern analysis
patterns = {
  favorite_products: top 3 product types by order count,
  favorite_colors: top 3 colors by usage,
  preferred_complexity: avg(design.complexity),
  preferred_style: mode(design.style),
  price_sensitivity: "budget" if avg_order < $50 else "moderate" else "premium",
  bulk_buyer: true if any order.quantity > 12,
  seasonal_customer: true if orders clustered in specific months,
  gift_buyer: true if notes contain "gift"
}
```

**Behavioral Insights**:
- **Repeat Buyer**: Orders same product type >3 times
- **Explorer**: Orders 4+ different product types
- **Loyal to Brand**: Always uses same fabric/thread brand
- **Customizer**: High percentage of custom orders
- **Event-Driven**: Orders tied to specific events (teams, holidays)

#### 5. Generate Recommendations

**Cross-Sell Opportunities**:
```
If customer orders:
- Coozies → Suggest matching bowl holders
- Team products → Suggest custom designs
- Single items → Suggest bulk discounts
- Seasonal items → Suggest upcoming season products

If customer likes:
- Specific color → Show new fabrics in that color
- Specific style → Recommend new designs in that style
- Complex designs → Suggest custom design service
```

**Retention Strategies**:
```
Based on recency:
- Active (< 30 days): Thank you message, ask for referral
- Recent (30-60 days): New product announcement
- Cooling (60-90 days): "We miss you" email with 10% discount
- At Risk (> 90 days): Special offer, ask for feedback
```

**Upsell Opportunities**:
```
- If avg_order < $50: Offer free shipping on orders > $75
- If multiple small orders: Suggest bulk discount program
- If single product type: Introduce complementary products
- If high LTV: Invite to VIP rewards program
```

#### 6. Format Customer Profile

**Profile Structure**:
```
💖 Customer Insights: [Name]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
👤 PROFILE OVERVIEW

Name: [First] [Last]
Tier: [🌸/🌺/🌷/👑] [Tier Name]
Status: [✅/👋/⚠️/❄️] [Activity Status]
Member Since: [Date] ([X] months)
Last Order: [Date] ([X] days ago)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
💰 VALUE METRICS

Lifetime Value: $[X,XXX.XX]
Total Orders: [XX]
Average Order: $[XX.XX]
Order Frequency: Every [X] days

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
💝 PREFERENCES

Favorite Products:
1. [Product Type] ([X] orders)
2. [Product Type] ([X] orders)
3. [Product Type] ([X] orders)

Favorite Colors:
🎨 [Color 1], [Color 2], [Color 3]

Favorite Styles:
✨ [Style] designs ([X]% of orders)

Price Range:
💰 [Budget/Moderate/Premium] ($[X]-$[Y] typical)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 BEHAVIOR PATTERNS

✓ [Pattern 1 description]
✓ [Pattern 2 description]
✓ [Pattern 3 description]

Order History Highlights:
- First order: [Product] on [Date]
- Largest order: [Product] × [Qty] for $[XXX]
- Most recent: [Product] on [Date]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🎯 RECOMMENDATIONS

💡 Cross-Sell Opportunities:
- [Product they haven't tried] - Based on their love of [X]
- [Complementary item] - Perfect with their favorite [Y]
- [Seasonal product] - [Season] is coming!

🌟 Personalization Ideas:
- Suggest [Color] fabrics in new shipment
- Show [Style] designs from library
- Offer bulk pricing for [Product Type]

📧 Next Steps:
[Action based on recency status]
- When: [Timing recommendation]
- Message: [Suggested outreach]
- Offer: [Promotion/discount if applicable]

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Keep nurturing this relationship! 🌸
```

#### 7. Format Response

Return structured JSON:
```json
{
  "status": "success",
  "customer": {
    "id": 3,
    "name": "Sarah Johnson",
    "email": "sarah@example.com",
    "tier": "flourishing",
    "status": "active",
    "member_since": "2023-06-15",
    "last_order_days_ago": 12
  },
  "metrics": {
    "lifetime_value": 687.50,
    "total_orders": 8,
    "avg_order_value": 85.94,
    "order_frequency_days": 45,
    "orders_per_month": 0.67
  },
  "preferences": {
    "favorite_products": [
      {"type": "coozie", "count": 5, "total_spent": 360.00}
    ],
    "favorite_colors": ["Blue", "Gold", "Coral"],
    "favorite_styles": ["Modern"],
    "price_range": "moderate"
  },
  "patterns": [
    "Repeat buyer of coozies",
    "Team event customer (Eagles, Lions)",
    "Prefers modern designs",
    "Orders in bulk (12-24 items)"
  ],
  "recommendations": {
    "cross_sell": [
      "Matching bowl holders in team colors",
      "Custom design with team logo"
    ],
    "personalization": [
      "New blue fabric arrivals",
      "Modern geometric designs"
    ],
    "next_steps": {
      "action": "send_product_showcase",
      "timing": "within_week",
      "message": "New team colors just arrived!",
      "offer": null
    }
  },
  "formatted_report": "💖 Customer Insights: Sarah Johnson..."
}
```

### Error Handling

- **Customer not found**: Return error with suggestion to check customer ID
- **No order history**: Provide basic profile, suggest first order ideas
- **Incomplete data**: Note missing info, provide analysis on available data

### Success Criteria

- Complete customer profile generated
- Metrics accurately calculated
- Patterns identified from order history
- Actionable recommendations provided
- Formatted in Fresh & Girly style

### Integration Points

- **Customer Profile Page**: Display insights in sidebar
- **Order Form**: Pre-fill with preferences when creating new order
- **Email Marketing**: Use insights for personalized campaigns
- **CRM Dashboard**: Show customer health scores

### Example Invocation

```java
String prompt = String.format(
    "Analyze customer %d (%s) and provide detailed insights with recommendations",
    customerId,
    customerName
);

AgentResult result = agentOrchestrator.runAgent("customer-insights", prompt);
```

### Notes

- Update insights after each new order
- Track recommendation acceptance rate to improve suggestions
- Use insights to segment customers for targeted marketing
- Privacy: Only authorized users should see full customer insights
- Consider GDPR/privacy when storing behavioral data
- Use warm, personal language to make insights feel caring, not creepy
