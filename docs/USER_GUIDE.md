# StitchCraft Studio - User Guide

## Getting Started

### Logging In

1. Navigate to http://localhost:8080
2. Enter credentials:
   - Username: `admin`
   - Password: `admin123`
3. Click "Login"

## Dashboard

The dashboard provides an at-a-glance view of your business:

- **Inventory Summary**: Total fabrics, threads, and supplies
- **Orders Summary**: Pending and in-progress orders
- **Alerts**: Low stock warnings
- **AI Agents**: Quick access to AI-powered features

### Quick Actions

- **New Order**: Create a new customer order
- **Add Fabric**: Add new fabric to inventory
- **Upload Design**: Upload a new embroidery design
- **Generate Report**: Create business analytics reports

## Managing Inventory

### Fabrics

**View Fabrics**
1. Click "Inventory" → "Fabrics"
2. Browse the fabric list
3. Look for low stock warnings (yellow badge)

**Add Fabric**
1. Click "Add Fabric" button
2. Fill in details:
   - Name (e.g., "Red Fleece Premium")
   - Type (cotton, fleece, vinyl, etc.)
   - Color
   - Quantity in yards
   - Cost per yard
   - Location (cabinet/shelf)
3. Click "Save"

**Edit/Delete Fabric**
- Click the eye icon to view details
- Click the trash icon to delete

### Threads

**View Threads**
1. Click "Inventory" → "Threads"
2. Browse organized by brand and color
3. Check quantity of spools

**Add Thread**
1. Click "Add Thread"
2. Enter:
   - Brand (Brother, Gütermann, etc.)
   - Color code
   - Color name
   - Number of spools
   - Spool size (500m, 1000m)
   - Location

### Supplies

**View Supplies**
1. Click "Inventory" → "Supplies"
2. Browse by category
3. Monitor quantities

**Categories**:
- Zippers
- Batting
- Stabilizer
- Fasteners (velcro, snaps, elastic)

## Managing Orders

### Create New Order

1. Click "Orders" → "New Order"
2. Fill in order details:
   - Select customer (or add new)
   - Choose product type:
     - Coozie
     - Bowl Holder
     - Costume Repair
   - Enter quantity
   - Set order date and due date
   - Add customization details (team name, logo, etc.)

3. **Use AI to Calculate Price**:
   - Click "Calculate Price (AI)"
   - The Order Agent will analyze:
     - Material costs
     - Labor time
     - Complexity factor
   - Suggested price will be displayed

4. Click "Create Order"

### View Orders

1. Click "Orders"
2. See all orders with status:
   - **Pending** (yellow): Not started
   - **In Progress** (blue): Currently working
   - **Completed** (green): Finished
   - **Delivered** (purple): Delivered to customer

### View Order Details

1. Click on an order in the list
2. View complete information:
   - Customer details
   - Product specifications
   - Pricing breakdown (price, cost, profit)
   - Customization notes

## Managing Designs

### View Design Library

1. Click "Designs"
2. Browse available designs
3. Each design shows:
   - Name
   - Category (sports, holiday, custom, dance)
   - Complexity level
   - Estimated time

### Upload New Design

1. Click "Upload Design"
2. Enter design information:
   - Name
   - Category
   - Complexity (simple, medium, complex)
   - Estimated time in minutes
   - Upload design file (.dst, .pes, .jef)
   - Add notes

## Using AI Agents

### Check Inventory with AI

1. Go to Dashboard
2. Click "Check Inventory" in the Alerts card
3. The Inventory Agent will:
   - Analyze stock levels
   - Identify low stock items
   - Provide reorder recommendations
   - Calculate total inventory value

### Get Intelligent Pricing

1. When creating an order, click "Calculate Price (AI)"
2. The Order Agent analyzes:
   - Material requirements
   - Labor time based on complexity
   - Current material costs
   - Profit margin
3. Provides recommended pricing

### Generate Business Reports

1. Click "Generate Report" on Dashboard
2. The Report Agent creates:
   - Sales summary
   - Revenue analysis
   - Popular products
   - Profitability insights

### Run Multi-Agent Demo

1. Click "Run Demo" on Dashboard
2. Executes multiple agents:
   - Inventory check
   - Sales report
3. View combined results

## Tips and Best Practices

### Inventory Management

- **Update quantities immediately** after use
- **Set reorder points** for frequently used materials
- **Use location codes** consistently for easy finding
- **Review low stock alerts** weekly

### Order Management

- **Use AI pricing** for consistency
- **Add detailed customization notes** to avoid errors
- **Set realistic due dates** based on AI time estimates
- **Update order status** as work progresses

### Design Library

- **Categorize designs** properly for easy searching
- **Include estimated times** for better scheduling
- **Tag designs** with relevant keywords
- **Archive old/unused designs**

### Customer Service

- **Maintain customer notes** for preferences
- **Track repeat customers** for loyalty programs
- **Document special requests**
- **Follow up after delivery**

## Keyboard Shortcuts

- `Ctrl+H` or `Cmd+H`: Go to Home/Dashboard
- `Ctrl+I` or `Cmd+I`: Go to Inventory
- `Ctrl+O` or `Cmd+O`: Go to Orders
- `Ctrl+D` or `Cmd+D`: Go to Designs

## Troubleshooting

### Can't Login
- Verify username: `admin`
- Verify password: `admin123`
- Check that application is running on port 8080

### Low Stock Alerts Not Showing
- Ensure inventory quantities are entered correctly
- Check that thresholds are set appropriately
- Refresh the dashboard

### AI Agents Not Working
- Check browser console for errors
- Verify network connection
- Try refreshing the page

### Orders Not Saving
- Ensure all required fields are filled
- Check customer is selected
- Verify dates are valid

## Getting Help

For additional assistance:
1. Check the [API Documentation](API.md)
2. Review the [Database Documentation](DATABASE.md)
3. Consult the [Agent System Documentation](AGENTS.md)
4. Review application logs in `logs/stitchcraft-studio.log`
