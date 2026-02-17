# StitchCraft Studio - Build Tools Guide

This document explains all the tools that will be used during the build process and their purposes.

---

## Tools Overview

### 1. **Task Tool** (Primary Build Tool)
**Purpose:** Spawn specialized AI agents to handle different parts of the build

**How it works:**
- I spawn autonomous agents that work independently
- Each agent has specific expertise (backend, frontend, database, etc.)
- Agents can run in parallel or sequentially
- Each agent has its own context and tools

**Usage in this project:**
- **Plan Agent** - Creates detailed implementation plan (you rejected this since we already have the plan)
- **General-purpose Agent** - Will act as Build Orchestrator to coordinate all build agents
- **Multiple parallel agents** - Backend, Frontend, Database, Integration, Documentation agents

**Example:**
```
Task(subagent_type="general-purpose",
     description="Build Backend Agent",
     prompt="Create Spring Boot backend with Java 21...")
```

---

### 2. **Write Tool**
**Purpose:** Create new files from scratch

**How it works:**
- Creates files with specified content
- Overwrites if file already exists
- Used for generating code, config files, documentation

**Usage in this project:**
- Create `pom.xml` (Maven build file)
- Create Java source files (models, repositories, services, controllers)
- Create Thymeleaf templates (HTML files)
- Create configuration files (application.properties, logback.xml)
- Create SQL scripts (schema.sql, seed_data.sql)
- Create documentation files (README.md, API docs)

**Example files to create:**
- `pom.xml`
- `src/main/java/com/stitchcraft/studio/StitchCraftStudioApplication.java`
- `src/main/resources/application.properties`
- `database/schema.sql`

---

### 3. **Edit Tool**
**Purpose:** Modify existing files with precise string replacements

**How it works:**
- Finds exact string in file
- Replaces with new string
- Used for updating existing code, adding features

**Usage in this project:**
- Update pom.xml if dependencies need adjustment
- Modify configuration files
- Update Java classes after initial creation
- Fix issues discovered during testing

---

### 4. **Read Tool**
**Purpose:** Read file contents to understand existing code

**How it works:**
- Returns file content with line numbers
- Can read full file or specific ranges
- Essential before making edits

**Usage in this project:**
- Read IMPLEMENTATION_PLAN.md to understand requirements
- Read generated code to verify correctness
- Read test results
- Read build output
- Check configuration files

---

### 5. **Bash Tool**
**Purpose:** Execute terminal commands

**How it works:**
- Runs shell commands in the terminal
- Used for build operations, testing, file management

**Usage in this project:**
- Create directory structure: `mkdir -p src/main/java/...`
- Build project: `mvn clean install`
- Run tests: `mvn test`
- Start application: `mvn spring-boot:run`
- Check Java/Maven versions: `java -version`, `mvn -version`
- Git operations (if needed): `git init`, `git add`, `git commit`

---

### 6. **Glob Tool**
**Purpose:** Find files by pattern

**How it works:**
- Searches for files matching patterns like `**/*.java`
- Returns list of matching file paths
- Faster than using `find` command

**Usage in this project:**
- Find all Java files: `**/*.java`
- Find all test files: `**/test/**/*.java`
- Find all templates: `**/*.html`
- Verify file structure

---

### 7. **Grep Tool**
**Purpose:** Search file contents for patterns

**How it works:**
- Searches code for specific text or regex patterns
- Can filter by file type
- Returns matching lines with context

**Usage in this project:**
- Search for specific class definitions
- Find usage of certain methods
- Check for configuration values
- Verify dependencies are used correctly

---

## Build Process - Tool Usage Sequence

### Phase 1: Setup & Verification
1. **Read** - Read `IMPLEMENTATION_PLAN.md` to understand requirements
2. **Bash** - Check Java version (`java -version`)
3. **Bash** - Check Maven version (`mvn -version`)
4. **Bash** - Create directory structure (`mkdir -p src/main/java/...`)

### Phase 2: Spawn Build Orchestrator
1. **Task** - Spawn general-purpose agent as Build Orchestrator
   - This agent will coordinate all other build agents
   - It will spawn: Backend, Frontend, Database, Integration, Documentation agents

### Phase 3: Backend Agent (via Task)
**The spawned Backend Agent will use:**
1. **Write** - Create `pom.xml` with Java 21, Spring Boot 3.5.x dependencies
2. **Write** - Create main application class
3. **Write** - Create domain models (Fabric, Thread, Order, etc.)
4. **Write** - Create repositories (JPA interfaces)
5. **Write** - Create services (business logic)
6. **Write** - Create controllers (REST endpoints)
7. **Write** - Create DTOs
8. **Write** - Create exception classes
9. **Write** - Create agent orchestrator service
10. **Bash** - Verify compilation (`mvn compile`)

### Phase 4: Database Agent (via Task)
**The spawned Database Agent will use:**
1. **Write** - Create `database/schema.sql`
2. **Write** - Create `database/seed_data.sql`
3. **Write** - Create `.claude/settings.json` (MCP config)
4. **Write** - Create migration scripts
5. **Bash** - Initialize database (`sqlite3 database.db < schema.sql`)

### Phase 5: Frontend Agent (via Task)
**The spawned Frontend Agent will use:**
1. **Write** - Create base layout template (`templates/layout/main.html`)
2. **Write** - Create dashboard template
3. **Write** - Create inventory templates (fabrics, threads, supplies)
4. **Write** - Create order templates (list, create, details)
5. **Write** - Create design templates
6. **Write** - Create report templates
7. **Write** - Create CSS files (main.css, theme.css)
8. **Write** - Create JavaScript files (dashboard.js, inventory.js, orders.js)

### Phase 6: Integration Agent (via Task)
**The spawned Integration Agent will use:**
1. **Write** - Create `SecurityConfig.java`
2. **Write** - Create `DatabaseConfig.java`
3. **Write** - Create integration test classes
4. **Write** - Create `logback-spring.xml`
5. **Bash** - Run tests (`mvn test`)
6. **Read** - Check test results
7. **Edit** - Fix any issues found during testing

### Phase 7: Documentation Agent (via Task)
**The spawned Documentation Agent will use:**
1. **Read** - Read all generated code to understand implementation
2. **Write** - Create `README.md`
3. **Write** - Create `docs/API.md`
4. **Write** - Create `docs/DATABASE.md`
5. **Write** - Create `docs/AGENTS.md`
6. **Write** - Create `docs/USER_GUIDE.md`
7. **Write** - Create `docs/DEVELOPER_GUIDE.md`

### Phase 8: Final Verification
1. **Bash** - Build entire project (`mvn clean install`)
2. **Bash** - Run all tests (`mvn test`)
3. **Read** - Check build logs
4. **Bash** - Start application (`mvn spring-boot:run`)
5. **Bash** - Test REST endpoints (curl commands)
6. **Glob** - Verify all expected files exist
7. **Grep** - Search for any TODO or FIXME comments

---

## Parallel vs Sequential Tool Usage

### Parallel (Multiple agents working simultaneously)
- Backend Agent + Database Agent (can work in parallel)
- Frontend Agent (can work while backend is being built)
- Documentation Agent (can start once code is ready)

### Sequential (Must happen in order)
1. Setup (directories, verification) → FIRST
2. Build agents create code → SECOND
3. Integration tests → THIRD (needs code to exist)
4. Final build and verification → LAST

---

## Tool Usage Statistics (Estimated)

**Total tools calls for complete build: ~150-200**

Breakdown:
- **Write**: ~80-100 calls (creating all files)
- **Bash**: ~30-40 calls (mkdir, mvn commands, git)
- **Read**: ~20-30 calls (verifying files, checking output)
- **Task**: ~6-8 calls (spawning agents)
- **Edit**: ~10-15 calls (fixing issues, updates)
- **Glob**: ~5-10 calls (finding files)
- **Grep**: ~5-10 calls (searching code)

---

## Agent Hierarchy

```
Main Claude Session (You and Me)
    ↓
    └─ Task: Build Orchestrator Agent
        ↓
        ├─ Task: Backend Agent
        │   └─ Uses: Write, Read, Bash, Edit
        │
        ├─ Task: Database Agent
        │   └─ Uses: Write, Bash
        │
        ├─ Task: Frontend Agent
        │   └─ Uses: Write, Read
        │
        ├─ Task: Integration Agent
        │   └─ Uses: Write, Read, Bash, Edit
        │
        └─ Task: Documentation Agent
            └─ Uses: Read, Write, Glob, Grep
```

---

## Progress Tracking

I will use the **TaskCreate** and **TaskUpdate** tools to track progress:

**Tasks to track:**
1. Setup project structure
2. Spawn Build Orchestrator
3. Backend implementation
4. Database setup
5. Frontend implementation
6. Integration and testing
7. Documentation
8. Final verification

Each task will show status: `pending` → `in_progress` → `completed`

You can see progress in real-time as tasks are updated.

---

## Key Benefits of This Approach

1. **Modular**: Each agent focuses on one area of expertise
2. **Parallel**: Multiple agents can work simultaneously
3. **Traceable**: Every file creation is explicit and documented
4. **Verifiable**: Tests and builds confirm everything works
5. **Educational**: You can see exactly what tools are used for what purpose
6. **Reproducible**: The same process can be used for other projects

---

## Next Steps

Once you approve, I will:

1. Create project structure
2. Spawn Build Orchestrator agent
3. Build Orchestrator will spawn all other agents
4. Monitor progress and report completion
5. Run final verification

Ready to proceed! 🚀
