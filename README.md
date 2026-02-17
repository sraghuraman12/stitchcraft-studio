# StitchCraft Studio

**Tagline:** "Orchestrating Creativity with Intelligence"

A production-quality Spring Boot application demonstrating a dual-layer multi-agent architecture for managing a sewing and crafts business.

## Overview

StitchCraft Studio is a comprehensive business management system that showcases both **build-time** and **runtime** multi-agent architectures:

- **Build-Time Agents**: AI agents that constructed this application
- **Runtime Agents**: AI agents embedded in the application for intelligent business operations

## Technology Stack

### Backend
- Java 21
- Spring Boot 3.5.0
- Spring Data JPA
- Spring Security
- SQLite Database
- Lombok
- MapStruct

### Frontend
- Thymeleaf
- Bootstrap 5
- jQuery
- Font Awesome
- Chart.js (for future analytics)

### AI/Agent Integration
- Runtime Agent Orchestrator (Java service)
- RESTful API for agent operations
- JSON-based agent communication

## Features

### Core Functionality
- **Inventory Management**: Track fabrics, threads, and supplies
- **Order Management**: Create, track, and manage customer orders
- **Design Library**: Manage embroidery designs and patterns
- **Customer Management**: Store customer information and history
- **Project Tracking**: Link orders to materials and designs

### AI-Powered Features (Runtime Agents)
- **Inventory Agent**: Stock monitoring, low stock alerts, reorder suggestions
- **Order Agent**: Intelligent pricing, work ticket generation, material allocation
- **Design Agent**: Fabric-design matching, color coordination, customization suggestions
- **Report Agent**: Sales analytics, profitability analysis, business intelligence

## Quick Start

### Prerequisites
- Java 21 or higher
- Maven 3.6 or higher
- SQLite 3

### Installation

1. **Clone or navigate to the project directory**
   ```bash
   cd /Users/cheeroo/Documents/personal/AI/Claude/Spring/stitchcraft-studio
   ```

2. **Initialize the database**
   ```bash
   chmod +x database/init_database.sh
   ./database/init_database.sh
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access the application**
   - URL: http://localhost:8080
   - Username: `admin`
   - Password: `admin123`

## Project Structure

```
stitchcraft-studio/
├── src/
│   ├── main/
│   │   ├── java/com/stitchcraft/studio/
│   │   │   ├── agent/              # Runtime agent orchestrator
│   │   │   ├── config/             # Spring configuration
│   │   │   ├── controller/         # REST & Thymeleaf controllers
│   │   │   ├── model/              # JPA entities
│   │   │   ├── repository/         # Spring Data repositories
│   │   │   ├── service/            # Business logic
│   │   │   └── exception/          # Custom exceptions
│   │   └── resources/
│   │       ├── static/             # CSS, JavaScript, images
│   │       ├── templates/          # Thymeleaf templates
│   │       └── application.properties
│   └── test/                       # Unit and integration tests
├── database/
│   ├── schema.sql                  # Database schema
│   ├── seed_data.sql              # Sample data
│   └── init_database.sh           # Initialization script
├── docs/                           # Documentation
├── pom.xml                         # Maven configuration
└── README.md
```

## Database Schema

The application uses SQLite with the following main tables:

- **fabrics**: Fabric inventory
- **threads**: Thread inventory
- **supplies**: Supplies inventory (zippers, batting, etc.)
- **customers**: Customer information
- **designs**: Embroidery designs and patterns
- **orders**: Customer orders
- **projects**: Links orders to materials and designs
- **project_materials**: Materials used in projects
- **inventory_transactions**: Inventory change history
- **agent_logs**: Agent execution history
- **agent_handoffs**: Async agent workflow management

## API Endpoints

### Inventory Management
- `GET /inventory/fabrics` - View fabrics
- `POST /inventory/fabrics` - Add fabric
- `GET /inventory/threads` - View threads
- `GET /inventory/supplies` - View supplies

### Order Management
- `GET /orders` - List all orders
- `POST /orders` - Create new order
- `GET /orders/{id}` - View order details

### Design Library
- `GET /designs` - View design library
- `POST /designs` - Add new design

### Agent Operations
- `POST /api/agents/execute` - Execute agent task
- `POST /api/agents/inventory/check-stock` - Check inventory
- `POST /api/agents/order/calculate-price` - Calculate order price
- `POST /api/agents/design/suggest-fabrics` - Get fabric suggestions
- `POST /api/agents/report/sales` - Generate sales report

## Runtime Agent System

The application includes a sophisticated runtime agent orchestrator that simulates intelligent business operations:

### Agent Types

1. **Inventory Agent**
   - Stock level monitoring
   - Low stock alerts
   - Reorder suggestions
   - Usage analytics

2. **Order Agent**
   - Intelligent pricing calculation
   - Work ticket generation
   - Material availability checking
   - Timeline estimation

3. **Design Agent**
   - Fabric-design matching
   - Color coordination
   - Customization suggestions
   - Trend analysis

4. **Report Agent**
   - Sales reports
   - Profitability analysis
   - Inventory reports
   - Business forecasting

### Using Agents

Agents can be triggered via the UI or API:

```javascript
// Example: Check inventory with AI
fetch('/api/agents/inventory/check-stock', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' }
})
.then(response => response.json())
.then(result => console.log(result));
```

## Configuration

### Database
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:sqlite:database/stitchcraft.db
```

### Security
Default user credentials are defined in `SecurityConfig.java`. For production, use a proper user management system.

### Logging
Logs are written to `logs/stitchcraft-studio.log`

## Development

### Running Tests
```bash
mvn test
```

### Building for Production
```bash
mvn clean package
java -jar target/stitchcraft-studio-1.0.0-SNAPSHOT.jar
```

## Business Context

This application is designed for a professional sewing and crafts studio that creates:
- Custom coozies (beverage holders)
- Bowl holders (soup bowls, team-themed)
- Costume repairs (dance team costumes)
- Custom embroidery projects

## Future Enhancements

- Real integration with Claude API for agent operations
- File upload for design files
- Advanced analytics dashboard with Chart.js
- Email notifications for low stock
- Invoice generation
- Multi-user support with role-based access
- Mobile-responsive improvements
- Export functionality (CSV, PDF)

## License

This is a demonstration project created for educational purposes.

## Support

For questions or issues, refer to the documentation in the `docs/` directory:
- [API Documentation](docs/API.md)
- [Database Schema](docs/DATABASE.md)
- [Agent System](docs/AGENTS.md)
- [User Guide](docs/USER_GUIDE.md)
- [Developer Guide](docs/DEVELOPER_GUIDE.md)

---

**Built with Claude Code** - A demonstration of AI-powered application development.
