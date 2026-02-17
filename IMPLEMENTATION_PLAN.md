# StitchCraft Studio - Implementation Plan

## Project Overview

**Name:** StitchCraft Studio
**Tagline:** "Orchestrating Creativity with Intelligence"
**Location:** `/Users/cheeroo/Documents/personal/AI/Claude/Spring/stitchcraft-studio/`

**Dual-Layer Multi-Agent Architecture:**
1. **Build-Time Agents** - AI agents that write the application code
2. **Runtime Agents** - AI agents embedded in the application for business operations

---

## Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                     BUILD PHASE (Development)                    │
│                                                                  │
│  Build Orchestrator → Spawns Build Agents                       │
│         ↓                                                        │
│  ┌──────────┬──────────┬──────────┬──────────┬──────────┐      │
│  │ Backend  │ Frontend │ Database │Integration│   Docs   │      │
│  │  Agent   │  Agent   │  Agent   │  Agent    │  Agent   │      │
│  └────┬─────┴────┬─────┴────┬─────┴────┬──────┴────┬─────┘      │
│       │          │          │          │           │            │
│       └──────────┴──────────┴──────────┴───────────┘            │
│                          ↓                                       │
│              Generates Complete Application                      │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                    RUNTIME PHASE (Production)                    │
│                                                                  │
│  ┌─────────────────────────────────────────────────┐           │
│  │         Thymeleaf UI (Professional Theme)        │           │
│  │  Dashboard • Inventory • Orders • Designs • Reports│         │
│  └───────────────────────┬─────────────────────────┘           │
│                          ↓                                       │
│  ┌─────────────────────────────────────────────────┐           │
│  │          Spring REST API Controllers             │           │
│  │  /inventory • /orders • /designs • /orchestrate  │           │
│  └───────────────────────┬─────────────────────────┘           │
│                          ↓                                       │
│  ┌─────────────────────────────────────────────────┐           │
│  │       Runtime Orchestrator Service               │           │
│  │   (Autonomous Agent Coordination Engine)         │           │
│  │   - Spawns agents via Claude API                 │           │
│  │   - Manages workflows and handoffs               │           │
│  │   - Stores results in database                   │           │
│  └───────────────────────┬─────────────────────────┘           │
│                          ↓                                       │
│         ┌────────────────┼────────────────┐                     │
│         ↓                ↓                ↓                     │
│  ┌──────────┐    ┌──────────┐    ┌──────────┐                 │
│  │Inventory │    │  Order   │    │  Design  │                 │
│  │  Agent   │    │  Agent   │    │  Agent   │                 │
│  │          │    │          │    │          │                 │
│  │• Stock   │    │• Process │    │• Match   │    ┌──────────┐ │
│  │• Alerts  │    │• Price   │    │• Suggest │    │ Report   │ │
│  │• Purchase│    │• Generate│    │• Preview │    │  Agent   │ │
│  └────┬─────┘    └────┬─────┘    └────┬─────┘    │          │ │
│       │               │               │          │• Analytics│ │
│       │               │               │          │• Insights │ │
│       │               │               │          └────┬─────┘ │
│       └───────────────┴───────────────┴───────────────┘       │
│                          ↓                                       │
│  ┌─────────────────────────────────────────────────┐           │
│  │              SQLite Database                     │           │
│  │  fabrics • threads • supplies • orders           │           │
│  │  customers • designs • projects • agent_logs     │           │
│  └─────────────────────────────────────────────────┘           │
└─────────────────────────────────────────────────────────────────┘
```

---

## Technology Stack

### Backend
- **Java 21**
- **Spring Boot 3.5.x** (latest stable in 3.5 series)
- **Spring Web** (REST controllers)
- **Spring Data JPA** (database access)
- **Spring Security** (authentication)
- **SQLite** (database via `sqlite-jdbc`)
- **Lombok** (reduce boilerplate)
- **MapStruct** (DTO mapping)
- **Maven** (build tool)

### Frontend
- **Thymeleaf 3.1+** (template engine)
- **Bootstrap 5** (responsive design)
- **Chart.js** (analytics charts)
- **jQuery** (AJAX, DOM manipulation)
- **Font Awesome** (icons)

### AI/Agent Integration
- **Claude Code Task API** (spawn agents)
- **MCP SQLite Server** (agent database access)
- **Custom Orchestrator** (Java service)

---

## Phase 1: Build-Time Multi-Agent System

### Build Orchestrator
**Purpose:** Coordinates build agents to construct the entire application

**Workflow:**
1. Parse implementation plan
2. Spawn Backend Agent → Create Spring Boot structure
3. Spawn Database Agent → Create schema and migrations
4. Spawn Frontend Agent → Create Thymeleaf templates
5. Spawn Integration Agent → Connect all layers, add tests
6. Spawn Documentation Agent → Generate comprehensive docs

### Build-Time Agents

#### 1. Backend Agent (Token Budget: 50k)
**Responsibilities:**
- Spring Boot project setup (Maven pom.xml with Java 21, Spring Boot 3.5.x)
- Domain models (Fabric, Thread, Order, Customer, Design, Project)
- JPA Repositories
- Service layer (business logic)
- REST Controllers
- DTOs and mappers
- Exception handling
- Configuration (application.properties)
- Runtime agent orchestrator service

**Deliverables:**
- `src/main/java/com/stitchcraft/studio/model/**`
- `src/main/java/com/stitchcraft/studio/repository/**`
- `src/main/java/com/stitchcraft/studio/service/**`
- `src/main/java/com/stitchcraft/studio/controller/**`
- `src/main/java/com/stitchcraft/studio/agent/**` (Runtime orchestrator)
- `pom.xml`

#### 2. Frontend Agent (Token Budget: 40k)
**Responsibilities:**
- Thymeleaf templates (professional design)
- Responsive layouts
- Dashboard (inventory summary, recent orders, alerts)
- Inventory management UI (fabrics, threads, supplies)
- Order management UI (create, track, complete)
- Design library UI (browse, upload, link to projects)
- Reports UI (analytics, charts)
- CSS styling (professional theme - clean, modern)
- JavaScript (interactive features, AJAX calls)

**Deliverables:**
- `src/main/resources/templates/**/*.html`
- `src/main/resources/static/css/**`
- `src/main/resources/static/js/**`
- `src/main/resources/static/images/**`

#### 3. Database Agent (Token Budget: 30k)
**Responsibilities:**
- SQLite schema design
- Tables: fabrics, threads, supplies, orders, customers, designs, projects, agent_logs, inventory_transactions
- Indexes for performance
- Foreign keys and constraints
- Seed data (sample fabrics, threads, designs)
- Migration scripts
- MCP configuration for agent access

**Deliverables:**
- `database/schema.sql`
- `database/seed_data.sql`
- `database/migrations/**`
- `.claude/settings.json` (MCP config)

#### 4. Integration Agent (Token Budget: 35k)
**Responsibilities:**
- Connect frontend to backend (REST endpoints)
- Integrate runtime orchestrator with controllers
- Write integration tests
- End-to-end workflow testing
- Security configuration (Spring Security - basic auth)
- Error handling and validation
- Logging configuration (SLF4J/Logback)

**Deliverables:**
- `src/test/java/**/*IntegrationTest.java`
- `src/main/java/com/stitchcraft/studio/config/SecurityConfig.java`
- `src/main/resources/logback-spring.xml`

#### 5. Documentation Agent (Token Budget: 25k)
**Responsibilities:**
- README.md (setup instructions, architecture overview)
- API documentation (REST endpoints)
- Database schema documentation
- Runtime agent workflow documentation
- User guide (how to use the application)
- Developer guide (how to extend agents)
- Deployment guide

**Deliverables:**
- `README.md`
- `docs/API.md`
- `docs/DATABASE.md`
- `docs/AGENTS.md`
- `docs/USER_GUIDE.md`
- `docs/DEVELOPER_GUIDE.md`

---

## Phase 2: Runtime Multi-Agent System

### Runtime Orchestrator Service
**Implementation:** Java Spring service that:
- Receives requests from REST controllers
- Spawns Claude agents via Task API (through Claude Code SDK or HTTP)
- Manages agent workflows and handoffs
- Stores agent results in database
- Provides status tracking for async operations

**Example:**
```java
@Service
public class AgentOrchestrator {
    public AgentResult processInventoryAlert(Long fabricId) {
        // Spawn Inventory Agent
        AgentTask task = taskApi.spawn(
            "inventory-agent",
            "Check stock levels and generate alert",
            Map.of("fabricId", fabricId)
        );
        // Wait for completion or return task ID for async tracking
        return task.await();
    }
}
```

### Runtime Agents

#### 1. Inventory Agent (Token Budget: 30k)
**Purpose:** Intelligent inventory management

**Capabilities:**
- **Stock Monitoring:** Check fabric/thread quantities
- **Low Stock Alerts:** Generate alerts when inventory drops below threshold
- **Reorder Suggestions:** Suggest what to purchase based on usage patterns
- **Usage Analytics:** Track which fabrics/threads are used most
- **Cost Tracking:** Monitor inventory value
- **Waste Detection:** Identify unused inventory (bought but never used)

**Triggers:**
- Manual: User clicks "Check Inventory" button
- Scheduled: Daily cron job
- Event: After completing an order (updates stock)

**Workflow File:** `.claude/runtime-workflows/inventory-agent.md`

#### 2. Order Agent (Token Budget: 35k)
**Purpose:** Intelligent order processing

**Capabilities:**
- **Cost Calculation:** Materials + labor + complexity → price
- **Work Ticket Generation:** Create detailed instructions
- **Timeline Estimation:** Estimate completion date based on complexity
- **Material Allocation:** Check if sufficient inventory exists
- **Order Optimization:** Suggest combining similar orders for efficiency
- **Customer Communication:** Generate order confirmation emails

**Triggers:**
- REST API: `POST /api/orders/process`
- Manual: User submits order form

**Workflow File:** `.claude/runtime-workflows/order-agent.md`

#### 3. Design Agent (Token Budget: 30k)
**Purpose:** Design assistance and matching

**Capabilities:**
- **Fabric-Design Matching:** Suggest which fabrics work with which designs
- **Color Coordination:** Recommend thread colors based on fabric
- **Design Previews:** Generate descriptions of how final product will look
- **Customization Suggestions:** Recommend variations (team logos, names, etc.)
- **Design Library Management:** Categorize and tag designs
- **Trend Analysis:** Identify popular design categories

**Triggers:**
- REST API: `POST /api/designs/suggest`
- Manual: User clicks "Get Suggestions" on order form

**Workflow File:** `.claude/runtime-workflows/design-agent.md`

#### 4. Report Agent (Token Budget: 30k)
**Purpose:** Business intelligence and analytics

**Capabilities:**
- **Sales Reports:** Revenue by product type, customer, time period
- **Inventory Reports:** Stock levels, turnover rate, obsolete items
- **Profitability Analysis:** Which products are most profitable
- **Customer Insights:** Repeat customers, average order value
- **Production Metrics:** Time per project, efficiency trends
- **Forecasting:** Predict future demand based on historical data

**Triggers:**
- Scheduled: Weekly/monthly report generation
- Manual: User requests custom report

**Workflow File:** `.claude/runtime-workflows/report-agent.md`

---

## Database Schema

### Core Tables

```sql
-- Fabrics
CREATE TABLE fabrics (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    type TEXT NOT NULL, -- cotton, fleece, vinyl, etc.
    color TEXT,
    pattern TEXT,
    quantity_yards REAL NOT NULL,
    cost_per_yard REAL,
    purchase_date DATE,
    vendor TEXT,
    location TEXT, -- which cabinet/shelf
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Threads
CREATE TABLE threads (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    brand TEXT NOT NULL, -- Brother, Gütermann, etc.
    color_code TEXT,
    color_name TEXT,
    quantity_spools INTEGER NOT NULL,
    spool_size TEXT, -- 500m, 1000m, etc.
    cost_per_spool REAL,
    location TEXT,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Supplies (zippers, batting, stabilizer, etc.)
CREATE TABLE supplies (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    category TEXT NOT NULL,
    quantity INTEGER NOT NULL,
    unit TEXT, -- pieces, yards, rolls
    cost_per_unit REAL,
    location TEXT,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Customers
CREATE TABLE customers (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT,
    phone TEXT,
    address TEXT,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Designs (embroidery files, patterns)
CREATE TABLE designs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    category TEXT, -- sports, holiday, custom, etc.
    file_path TEXT, -- path to design file
    thumbnail_path TEXT,
    complexity TEXT, -- simple, medium, complex
    estimated_time_minutes INTEGER,
    tags TEXT, -- JSON array of tags
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Orders
CREATE TABLE orders (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    customer_id INTEGER,
    order_date DATE NOT NULL,
    due_date DATE,
    status TEXT NOT NULL, -- pending, in_progress, completed, delivered
    product_type TEXT NOT NULL, -- coozie, bowl_holder, costume_repair
    quantity INTEGER NOT NULL DEFAULT 1,
    customization TEXT, -- team name, logo, personalization
    price REAL,
    cost REAL, -- materials cost
    profit REAL,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(id)
);

-- Projects (links orders to materials and designs)
CREATE TABLE projects (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    order_id INTEGER NOT NULL,
    design_id INTEGER,
    status TEXT NOT NULL,
    time_spent_minutes INTEGER DEFAULT 0,
    start_date DATE,
    completion_date DATE,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(id),
    FOREIGN KEY (design_id) REFERENCES designs(id)
);

-- Project Materials (many-to-many)
CREATE TABLE project_materials (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    project_id INTEGER NOT NULL,
    material_type TEXT NOT NULL, -- fabric, thread, supply
    material_id INTEGER NOT NULL,
    quantity_used REAL NOT NULL,
    unit TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (project_id) REFERENCES projects(id)
);

-- Inventory Transactions
CREATE TABLE inventory_transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    transaction_type TEXT NOT NULL, -- purchase, usage, adjustment
    item_type TEXT NOT NULL, -- fabric, thread, supply
    item_id INTEGER NOT NULL,
    quantity REAL NOT NULL,
    unit TEXT,
    cost REAL,
    reference_type TEXT, -- order, project, purchase
    reference_id INTEGER,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Agent Execution Logs
CREATE TABLE agent_logs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    agent_type TEXT NOT NULL, -- inventory, order, design, report
    operation TEXT NOT NULL,
    input_params TEXT, -- JSON
    output_result TEXT, -- JSON
    status TEXT NOT NULL, -- pending, in_progress, completed, failed
    execution_time_ms INTEGER,
    error_message TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP
);

-- Agent Handoffs (for async workflows)
CREATE TABLE agent_handoffs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    agent_type TEXT NOT NULL,
    operation TEXT NOT NULL,
    input_data TEXT NOT NULL, -- JSON
    status TEXT NOT NULL, -- pending, in_progress, completed, failed
    output_data TEXT, -- JSON
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## Project Structure

```
stitchcraft-studio/
├── .claude/
│   ├── settings.json                    # MCP configuration
│   ├── build-workflows/                 # Build-time agents
│   │   ├── orchestrator.md
│   │   ├── backend-agent.md
│   │   ├── frontend-agent.md
│   │   ├── database-agent.md
│   │   ├── integration-agent.md
│   │   └── documentation-agent.md
│   └── runtime-workflows/               # Runtime agents
│       ├── orchestrator.md
│       ├── inventory-agent.md
│       ├── order-agent.md
│       ├── design-agent.md
│       └── report-agent.md
├── docs/
│   ├── API.md
│   ├── DATABASE.md
│   ├── AGENTS.md
│   ├── USER_GUIDE.md
│   └── DEVELOPER_GUIDE.md
├── database/
│   ├── schema.sql
│   ├── seed_data.sql
│   └── migrations/
├── src/
│   ├── main/
│   │   ├── java/com/stitchcraft/studio/
│   │   │   ├── StitchCraftStudioApplication.java
│   │   │   ├── agent/
│   │   │   │   ├── AgentOrchestrator.java
│   │   │   │   ├── AgentTask.java
│   │   │   │   ├── AgentResult.java
│   │   │   │   └── TaskApi.java
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── DatabaseConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── DashboardController.java
│   │   │   │   ├── InventoryController.java
│   │   │   │   ├── OrderController.java
│   │   │   │   ├── DesignController.java
│   │   │   │   ├── ReportController.java
│   │   │   │   └── AgentController.java
│   │   │   ├── dto/
│   │   │   │   ├── FabricDTO.java
│   │   │   │   ├── OrderDTO.java
│   │   │   │   └── ...
│   │   │   ├── model/
│   │   │   │   ├── Fabric.java
│   │   │   │   ├── Thread.java
│   │   │   │   ├── Supply.java
│   │   │   │   ├── Customer.java
│   │   │   │   ├── Design.java
│   │   │   │   ├── Order.java
│   │   │   │   ├── Project.java
│   │   │   │   ├── ProjectMaterial.java
│   │   │   │   ├── InventoryTransaction.java
│   │   │   │   ├── AgentLog.java
│   │   │   │   └── AgentHandoff.java
│   │   │   ├── repository/
│   │   │   │   ├── FabricRepository.java
│   │   │   │   ├── ThreadRepository.java
│   │   │   │   ├── OrderRepository.java
│   │   │   │   └── ...
│   │   │   ├── service/
│   │   │   │   ├── InventoryService.java
│   │   │   │   ├── OrderService.java
│   │   │   │   ├── DesignService.java
│   │   │   │   ├── ReportService.java
│   │   │   │   └── AgentService.java
│   │   │   └── exception/
│   │   │       ├── ResourceNotFoundException.java
│   │   │       └── AgentExecutionException.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── logback-spring.xml
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   ├── main.css
│   │       │   │   └── theme.css
│   │       │   ├── js/
│   │       │   │   ├── dashboard.js
│   │       │   │   ├── inventory.js
│   │       │   │   └── orders.js
│   │       │   └── images/
│   │       │       └── logo.png
│   │       └── templates/
│   │           ├── layout/
│   │           │   ├── main.html
│   │           │   ├── header.html
│   │           │   └── footer.html
│   │           ├── dashboard.html
│   │           ├── inventory/
│   │           │   ├── fabrics.html
│   │           │   ├── threads.html
│   │           │   └── supplies.html
│   │           ├── orders/
│   │           │   ├── list.html
│   │           │   ├── create.html
│   │           │   └── details.html
│   │           ├── designs/
│   │           │   ├── library.html
│   │           │   └── upload.html
│   │           └── reports/
│   │               ├── sales.html
│   │               ├── inventory.html
│   │               └── profitability.html
│   └── test/
│       └── java/com/stitchcraft/studio/
│           ├── integration/
│           └── unit/
├── pom.xml
├── README.md
└── IMPLEMENTATION_PLAN.md
```

---

## Business Context

**Sewing Studio Operations:**
- Professional crafting operation with extensive thread inventory (hundreds of spools, organized by color)
- Large fabric storage cabinets (organized by color/type)
- Brother sewing machine with design files
- Computer workstation for designs
- Multiple work surfaces (cutting table, sewing stations)
- Organized storage bins and shelves

**Products:**
- Custom coozies (beverage holders)
- Bowl holders (soup bowls, team-themed)
- Costume repairs (dance team costumes)

**Inventory:**
- Fabrics (various types: cotton, fleece, vinyl, etc.)
- Threads (organized by color)
- Supplies (zippers, batting, stabilizer, etc.)

---

## Success Criteria

### Build Phase
- [ ] All 5 build agents complete successfully
- [ ] Application compiles (`mvn clean install`)
- [ ] All tests pass (`mvn test`)
- [ ] Application runs (`mvn spring-boot:run`)
- [ ] UI accessible at `http://localhost:8080`
- [ ] Database created and seeded
- [ ] MCP server configured

### Runtime Phase
- [ ] Inventory Agent executes and returns results
- [ ] Order Agent calculates pricing correctly
- [ ] Design Agent provides suggestions
- [ ] Report Agent generates analytics
- [ ] Agent logs stored in database
- [ ] Orchestrator API endpoints work
- [ ] UI triggers agents successfully

---

## Estimated Timeline

**Build Phase:**
- Build Orchestrator: 10 minutes
- Backend Agent: 30-40 minutes
- Database Agent: 15-20 minutes
- Frontend Agent: 40-50 minutes
- Integration Agent: 20-30 minutes
- Documentation Agent: 15-20 minutes
- **Total: ~2.5-3 hours** (mostly AI execution time)

**Runtime Phase Testing:**
- 20-30 minutes manual testing
- Verify all agents work correctly

---

## Key Features

### Build-Time Features
- Complete Spring Boot application generated by agents
- Professional UI (Thymeleaf + Bootstrap)
- RESTful API
- SQLite database with complete schema
- Security (Spring Security)
- Testing (integration + unit tests)
- Documentation (comprehensive guides)

### Runtime Features
- Autonomous inventory monitoring
- Intelligent order pricing
- Design-fabric matching suggestions
- Business intelligence reports
- Agent execution tracking
- Async workflow support
- Memory (agent results stored in DB)

### User Experience
- Professional, clean UI
- Dashboard with key metrics
- Easy inventory management (fabrics, threads, supplies)
- Order workflow (create → process → complete)
- Design library
- Analytics and reports
- AI-powered insights
