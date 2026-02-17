# StitchCraft Studio - Build Kickoff Prompt

Use this prompt to start the complete build process with the Build Orchestrator and all build-time agents.

---

## The Prompt

```
Implement a production-quality Spring Boot application called "StitchCraft Studio" for managing a professional sewing and crafts business.

DUAL-LAYER MULTI-AGENT ARCHITECTURE:
1. Use build-time agents to implement the application code
2. Embed runtime agents in the application for business intelligence

PROJECT CONTEXT:
Location: /Users/cheeroo/Documents/personal/AI/Claude/Spring/stitchcraft-studio/
Plan: Read IMPLEMENTATION_PLAN.md for complete specifications

BUSINESS DOMAIN:
- Sewing studio creating custom coozies, bowl holders, costume repairs
- Extensive fabric inventory (organized by color/type in cabinets)
- Thread inventory (hundreds of spools, organized by color)
- Brother sewing machine with design files
- Customer orders with customization (team logos, names, etc.)
- Multiple work surfaces (cutting table, sewing stations)

BUILD-TIME AGENTS (Implement the application):
1. Backend Agent - Spring Boot, JPA, REST controllers, services
2. Frontend Agent - Thymeleaf templates, Bootstrap UI, JavaScript
3. Database Agent - SQLite schema, seed data, MCP config
4. Integration Agent - Connect layers, tests, security
5. Documentation Agent - README, API docs, user guide

RUNTIME AGENTS (Embedded in the application):
1. Inventory Agent - Stock monitoring, alerts, reorder suggestions
2. Order Agent - Cost calculation, work tickets, timeline estimation
3. Design Agent - Fabric-design matching, color coordination
4. Report Agent - Analytics, sales reports, profitability analysis

TECHNOLOGY STACK:
- Backend: Java 21, Spring Boot 3.5.x, Spring Data JPA, Spring Security
- Frontend: Thymeleaf, Bootstrap 5, Chart.js, jQuery
- Database: SQLite (via sqlite-jdbc)
- Build: Maven
- AI Integration: Claude Code Task API, MCP SQLite Server

IMPLEMENTATION APPROACH:
Phase 1: Spawn Build Orchestrator
Phase 2: Build Orchestrator spawns all build agents
Phase 3: Build agents create complete application
Phase 4: Verify runtime orchestrator and agents work

Execute the complete build workflow now.
```

---

## Usage Instructions

1. Navigate to the project directory:
   ```bash
   cd /Users/cheeroo/Documents/personal/AI/Claude/Spring/stitchcraft-studio/
   ```

2. Start Claude Code in this directory:
   ```bash
   claude
   ```

3. Copy and paste the prompt above into Claude Code

4. The Build Orchestrator will:
   - Read the IMPLEMENTATION_PLAN.md
   - Spawn all 5 build agents in sequence
   - Coordinate their work
   - Create the complete application

5. After completion, test the application:
   ```bash
   mvn clean install
   mvn test
   mvn spring-boot:run
   ```

6. Access the UI at: `http://localhost:8080`

---

## Expected Outcomes

After running this prompt, you should have:

- Complete Spring Boot application with all layers implemented
- Database schema created and seeded with sample data
- Professional Thymeleaf UI with Bootstrap styling
- REST API endpoints for all operations
- Runtime agent orchestrator embedded in the application
- Comprehensive documentation
- Passing tests (unit + integration)
- MCP configuration for agent database access

---

## Next Steps After Build

1. **Test Runtime Agents:**
   - Trigger Inventory Agent via dashboard
   - Process an order to test Order Agent
   - Request design suggestions to test Design Agent
   - Generate reports to test Report Agent

2. **Customize for Production:**
   - Update security configuration
   - Configure production database
   - Adjust agent workflows
   - Customize UI theme

3. **Deploy:**
   - Package application: `mvn clean package`
   - Deploy JAR file to server
   - Configure environment variables
   - Set up scheduled jobs for agent triggers
