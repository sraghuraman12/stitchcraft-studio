# Design Recommendation Workflow

## Agent: design-assistant

### Purpose
Match designs to customer preferences and available inventory, suggest customizations, and estimate material requirements.

### Trigger Conditions
- User browses Design Library and clicks "Get Suggestions"
- Customer viewing order form clicks "Suggest Design"
- Manual invocation via `/suggest-design <customer_id>`
- API call from DesignController

### Execution Steps

#### 1. Gather Context

**Input Parameters**:
- `customer_id`: (optional) Customer to personalize for
- `occasion`: (optional) Event type (birthday, team event, gift, etc.)
- `color_preference`: (optional) Requested colors
- `style`: (optional) Modern, traditional, playful, elegant
- `product_type`: (optional) What product this design is for

#### 2. Analyze Customer Preferences

```sql
-- Customer's design history
SELECT
    d.id,
    d.name,
    d.style,
    d.description,
    d.complexity,
    COUNT(oi.id) as times_ordered,
    MAX(o.order_date) as last_ordered,
    AVG(o.total_amount) as avg_value
FROM designs d
JOIN order_items oi ON d.id = oi.design_id
JOIN orders o ON oi.order_id = o.id
WHERE o.customer_id = ?
GROUP BY d.id
ORDER BY times_ordered DESC, last_ordered DESC;

-- Customer's color preferences
SELECT
    f.color,
    COUNT(*) as usage_count,
    GROUP_CONCAT(DISTINCT oi.product_type) as used_for
FROM fabrics f
JOIN order_items oi ON f.id = oi.fabric_id
JOIN orders o ON oi.order_id = o.id
WHERE o.customer_id = ?
GROUP BY f.color
ORDER BY usage_count DESC
LIMIT 5;
```

#### 3. Query Available Designs

```sql
-- All active designs with popularity
SELECT
    d.id,
    d.name,
    d.style,
    d.description,
    d.complexity,
    d.estimated_time_minutes,
    d.file_path,
    d.thumbnail_path,
    COUNT(oi.id) as popularity_score,
    AVG(CASE WHEN o.order_date >= date('now', '-90 days') THEN 1 ELSE 0 END) as recent_popularity
FROM designs d
LEFT JOIN order_items oi ON d.id = oi.design_id
LEFT JOIN orders o ON oi.order_id = o.id
WHERE d.active = 1
GROUP BY d.id
ORDER BY popularity_score DESC;
```

#### 4. Match to Available Inventory

```sql
-- Fabrics that match design requirements and customer preferences
SELECT
    f.id,
    f.name,
    f.color,
    f.type,
    f.quantity_yards,
    f.price_per_yard,
    CASE
        WHEN f.color IN ([customer_favorite_colors]) THEN 3
        WHEN f.type = [design_required_type] THEN 2
        ELSE 1
    END as match_score
FROM fabrics f
WHERE f.quantity_yards > 0
ORDER BY match_score DESC, quantity_yards DESC;
```

#### 5. Estimate Material Requirements

**Material Estimation by Product Type**:
```
Coozie (can cooler):
- Fabric: 0.25 yards
- Thread: 1 spool shared across 20 items
- Supplies: 1 snap/button

Bowl Holder:
- Fabric: 0.5 yards (outer) + 0.5 yards (liner)
- Thread: 1 spool shared across 15 items
- Supplies: None

Costume Repair:
- Fabric: 0.1-1.0 yards (varies)
- Thread: 1 spool
- Supplies: Varies (zippers, buttons, patches)

Custom Order:
- Fabric: Based on design specs
- Thread: 1-2 spools
- Supplies: Based on design
```

**Complexity Adjustments**:
- Simple: Base estimates
- Medium: +20% material buffer
- Complex: +50% material buffer
- Custom: +100% material buffer

#### 6. Generate Design Recommendations

**Recommendation Structure**:
```
🎨 Design Suggestions for [Customer Name]

✨ PERFECT FOR YOU
━━━━━━━━━━━━━━━━━━

🌟 Design #1: [Name]
   Style: [Modern/Traditional/Playful/Elegant]
   Complexity: [Simple/Medium/Complex]
   Why this?: [Matches your love of blue / Similar to your last order / Trending this season]

   Suggested Colors:
   💝 [Color 1] ([Fabric name]) - Your favorite!
   🎨 [Color 2] ([Fabric name]) - Beautiful accent

   Materials Needed:
   - Fabric: [X] yards @ $[Y] = $[Z]
   - Thread: [Color] @ $[X]
   - Estimated Cost: $[Total]
   - Time: [X] hours

   [Thumbnail preview]

🌟 Design #2: [Name]
   [Similar structure...]

🌟 Design #3: [Name]
   [Similar structure...]

━━━━━━━━━━━━━━━━━━
💡 MORE OPTIONS

📊 TRENDING NOW
- [Design A] - [X] orders this month
- [Design B] - [Y] orders this month

🆕 JUST ADDED
- [Recently uploaded designs]

💖 BASED ON YOUR HISTORY
You love: [color/style patterns]
Try: [design that fits pattern but customer hasn't ordered]

🌈 COLOR PALETTE IDEAS
Based on available inventory:
- [Color combo 1]: [Fabric A] + [Fabric B]
- [Color combo 2]: [Fabric C] + [Fabric D]

✨ CUSTOMIZATION IDEAS
- Change [Design A] to use [Customer's favorite color]
- Combine elements from [Design B] + [Design C]
- Add personalization: name/initials/date
```

#### 7. Format Response

Return structured JSON:
```json
{
  "status": "success",
  "customer_profile": {
    "id": 3,
    "name": "Sarah Johnson",
    "favorite_colors": ["Blue", "Gold"],
    "favorite_styles": ["Modern"],
    "past_designs": [5, 8, 12]
  },
  "recommendations": [
    {
      "rank": 1,
      "design_id": 7,
      "design_name": "Geometric Chevron",
      "style": "Modern",
      "complexity": "medium",
      "match_reason": "Matches your favorite modern style + blue color",
      "suggested_fabrics": [
        {
          "id": 3,
          "name": "Royal Blue Cotton",
          "color": "Blue",
          "yards_needed": 0.25,
          "cost": 1.75
        }
      ],
      "estimated_cost": 8.50,
      "estimated_time_minutes": 20,
      "thumbnail_url": "/uploads/designs/chevron-thumb.png"
    }
  ],
  "trending_designs": [
    {"id": 5, "name": "Floral Burst", "orders_this_month": 12}
  ],
  "new_designs": [
    {"id": 15, "name": "Sunset Ombre", "uploaded": "2024-01-20"}
  ],
  "color_combinations": [
    {
      "combo": "Ocean Breeze",
      "colors": ["Turquoise", "Coral"],
      "fabric_ids": [4, 6],
      "match_score": 0.85
    }
  ],
  "customization_ideas": [
    "Add customer's initials in gold thread",
    "Create custom team logo version"
  ],
  "formatted_report": "🎨 Design Suggestions..."
}
```

### Error Handling

- **Customer not found**: Provide general trending recommendations
- **No designs available**: Suggest uploading new designs
- **Inventory too low**: Recommend designs requiring minimal materials
- **No match found**: Broaden search criteria and suggest top 5 popular designs

### Success Criteria

- At least 3 personalized design recommendations
- Material availability verified for each suggestion
- Cost estimates provided
- Reasoning explained in friendly language
- Formatted in Fresh & Girly style

### Integration Points

- **Design Library Page**: Display suggestions at top
- **Order Form**: Pre-fill design selection
- **Customer Profile**: Learn from design choices
- **Inventory**: Link fabric recommendations to stock

### Example Invocation

```java
Map<String, Object> params = new HashMap<>();
params.put("customer_id", 3);
params.put("product_type", "coozie");
params.put("occasion", "team event");
params.put("color_preference", "blue and gold");

String prompt = String.format(
    "Suggest designs for customer %d making %s for %s, preferring %s colors",
    params.get("customer_id"),
    params.get("product_type"),
    params.get("occasion"),
    params.get("color_preference")
);

AgentResult result = agentOrchestrator.runAgent("design-assistant", prompt);
```

### Notes

- Always show thumbnails if available
- Consider seasonal trends (holidays, sports seasons)
- Cross-reference with inventory to avoid suggesting unavailable options
- Offer customization ideas to increase order value
- Use visual language to help customer imagine final product
- Encourage creativity while respecting skill level
