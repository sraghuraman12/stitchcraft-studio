# StitchCraft Studio - Database Documentation

## Database Overview

StitchCraft Studio uses SQLite as its database engine, providing a lightweight, file-based database perfect for small to medium-sized applications.

**Database File**: `database/stitchcraft.db`

## Schema Diagram

```
┌─────────────┐
│  customers  │
└──────┬──────┘
       │
       │ 1:N
       │
┌──────▼──────┐      ┌──────────────┐
│   orders    │──────│   designs    │
└──────┬──────┘  N:1 └──────────────┘
       │
       │ 1:N
       │
┌──────▼──────┐      ┌──────────────────┐
│  projects   │──────│ project_materials│
└─────────────┘  1:N └──────────────────┘

┌─────────────┐  ┌─────────────┐  ┌─────────────┐
│   fabrics   │  │   threads   │  │   supplies  │
└─────────────┘  └─────────────┘  └─────────────┘

┌──────────────────────┐  ┌─────────────────┐
│inventory_transactions│  │   agent_logs    │
└──────────────────────┘  └─────────────────┘
```

## Tables

### fabrics
Stores fabric inventory information.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| name | TEXT | Fabric name |
| type | TEXT | Fabric type (cotton, fleece, vinyl, etc.) |
| color | TEXT | Color |
| pattern | TEXT | Pattern description |
| quantity_yards | REAL | Available quantity in yards |
| cost_per_yard | REAL | Cost per yard |
| purchase_date | DATE | When purchased |
| vendor | TEXT | Vendor name |
| location | TEXT | Storage location |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

**Indexes**:
- `idx_fabrics_type` on `type`
- `idx_fabrics_color` on `color`

### threads
Stores thread inventory information.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| brand | TEXT | Thread brand (Brother, Gütermann, etc.) |
| color_code | TEXT | Manufacturer color code |
| color_name | TEXT | Color name |
| quantity_spools | INTEGER | Number of spools |
| spool_size | TEXT | Spool size (500m, 1000m, etc.) |
| cost_per_spool | REAL | Cost per spool |
| location | TEXT | Storage location |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

**Indexes**:
- `idx_threads_brand` on `brand`
- `idx_threads_color` on `color_name`

### supplies
Stores other supplies (zippers, batting, stabilizer, etc.).

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| name | TEXT | Supply name |
| category | TEXT | Category (zippers, batting, stabilizer, etc.) |
| quantity | INTEGER | Available quantity |
| unit | TEXT | Unit of measurement (pieces, yards, rolls) |
| cost_per_unit | REAL | Cost per unit |
| location | TEXT | Storage location |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

**Indexes**:
- `idx_supplies_category` on `category`

### customers
Stores customer information.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| name | TEXT | Customer name |
| email | TEXT | Email address |
| phone | TEXT | Phone number |
| address | TEXT | Mailing address |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

### designs
Stores embroidery designs and patterns.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| name | TEXT | Design name |
| category | TEXT | Category (sports, holiday, custom, etc.) |
| file_path | TEXT | Path to design file |
| thumbnail_path | TEXT | Path to thumbnail image |
| complexity | TEXT | Complexity level (simple, medium, complex) |
| estimated_time_minutes | INTEGER | Estimated completion time |
| tags | TEXT | JSON array of tags |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

### orders
Stores customer orders.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| customer_id | INTEGER | Foreign key to customers |
| order_date | DATE | Order date |
| due_date | DATE | Due date |
| status | TEXT | Order status (pending, in_progress, completed, delivered) |
| product_type | TEXT | Product type (coozie, bowl_holder, costume_repair) |
| quantity | INTEGER | Quantity ordered |
| customization | TEXT | Customization details |
| price | REAL | Order price |
| cost | REAL | Material cost |
| profit | REAL | Calculated profit |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

**Indexes**:
- `idx_orders_status` on `status`
- `idx_orders_customer` on `customer_id`

### projects
Links orders to materials and designs.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| order_id | INTEGER | Foreign key to orders |
| design_id | INTEGER | Foreign key to designs |
| status | TEXT | Project status |
| time_spent_minutes | INTEGER | Time spent on project |
| start_date | DATE | Start date |
| completion_date | DATE | Completion date |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

**Indexes**:
- `idx_projects_order` on `order_id`

### project_materials
Tracks materials used in projects (many-to-many relationship).

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| project_id | INTEGER | Foreign key to projects |
| material_type | TEXT | Type (fabric, thread, supply) |
| material_id | INTEGER | ID of the material |
| quantity_used | REAL | Quantity used |
| unit | TEXT | Unit of measurement |
| created_at | TIMESTAMP | Creation timestamp |

### inventory_transactions
Tracks all inventory changes (purchases, usage, adjustments).

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| transaction_type | TEXT | Type (purchase, usage, adjustment) |
| item_type | TEXT | Item type (fabric, thread, supply) |
| item_id | INTEGER | ID of the item |
| quantity | REAL | Quantity changed |
| unit | TEXT | Unit of measurement |
| cost | REAL | Transaction cost |
| reference_type | TEXT | Reference type (order, project, purchase) |
| reference_id | INTEGER | Reference ID |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Transaction timestamp |

### agent_logs
Tracks agent execution history.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| agent_type | TEXT | Agent type (inventory, order, design, report) |
| operation | TEXT | Operation performed |
| input_params | TEXT | JSON input parameters |
| output_result | TEXT | JSON output result |
| status | TEXT | Execution status (pending, in_progress, completed, failed) |
| execution_time_ms | INTEGER | Execution time in milliseconds |
| error_message | TEXT | Error message if failed |
| created_at | TIMESTAMP | Start timestamp |
| completed_at | TIMESTAMP | Completion timestamp |

**Indexes**:
- `idx_agent_logs_type` on `agent_type`
- `idx_agent_logs_status` on `status`

### agent_handoffs
Manages asynchronous agent workflows.

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key |
| agent_type | TEXT | Agent type |
| operation | TEXT | Operation to perform |
| input_data | TEXT | JSON input data |
| status | TEXT | Status (pending, in_progress, completed, failed) |
| output_data | TEXT | JSON output data |
| created_at | TIMESTAMP | Creation timestamp |
| updated_at | TIMESTAMP | Last update timestamp |

## Initialization

To initialize the database with schema and seed data:

```bash
./database/init_database.sh
```

This script:
1. Creates the database file
2. Executes `schema.sql` to create tables and indexes
3. Executes `seed_data.sql` to populate sample data

## Migrations

For schema changes, create migration scripts in `database/migrations/` directory.

## Backup

To backup the database:

```bash
cp database/stitchcraft.db database/stitchcraft_backup_$(date +%Y%m%d).db
```

## Queries

### Common Queries

**Find low stock fabrics:**
```sql
SELECT * FROM fabrics WHERE quantity_yards < 2.0;
```

**Get pending orders:**
```sql
SELECT o.*, c.name as customer_name
FROM orders o
LEFT JOIN customers c ON o.customer_id = c.id
WHERE o.status = 'pending';
```

**Calculate total inventory value:**
```sql
SELECT
  SUM(quantity_yards * cost_per_yard) as fabric_value,
  (SELECT SUM(quantity_spools * cost_per_spool) FROM threads) as thread_value,
  (SELECT SUM(quantity * cost_per_unit) FROM supplies) as supply_value
FROM fabrics;
```

**Get agent execution statistics:**
```sql
SELECT
  agent_type,
  COUNT(*) as total_executions,
  AVG(execution_time_ms) as avg_time_ms,
  SUM(CASE WHEN status = 'completed' THEN 1 ELSE 0 END) as successful
FROM agent_logs
GROUP BY agent_type;
```
