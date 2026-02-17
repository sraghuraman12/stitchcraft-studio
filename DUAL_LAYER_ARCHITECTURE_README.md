# Dual-Layer Multi-Agent Architecture - Complete Documentation Package

## 📦 What You Have

This directory contains complete documentation and implementation for building applications using dual-layer multi-agent architecture.

## 🎯 Quick Navigation

### 1. **Main Documentation** (START HERE)
**File:** `docs/dual-layer-architecture-guide.html`

Open this in your browser for the complete professional guide:

```bash
open docs/dual-layer-architecture-guide.html
```

**Covers:**
- Overview & Concepts
- Architecture deep dive
- Build orchestrator implementation
- Runtime agents
- Claude API setup (Anthropic)
- AWS Bedrock setup (detailed)
- JSON configuration schema
- Spring Boot example (step-by-step)
- React example
- Best practices
- Troubleshooting

### 2. **Build Orchestrator** (THE TOOL)
**Directory:** `build-orchestrator/`

The actual Python tool that generates applications:

```bash
cd build-orchestrator

# Install dependencies
pip install -r requirements.txt

# Run orchestrator
python orchestrator.py config/spring-boot-example.json --provider bedrock
```

**Contents:**
- `orchestrator.py` - Main coordinator (500+ lines)
- `config/spring-boot-example.json` - Spring Boot project template
- `config/react-app-example.json` - React app template
- `requirements.txt` - Python dependencies
- `README.md` - Quick start guide

### 3. **Example Implementation** (THIS PROJECT)
**Current Project:** StitchCraft Studio

This entire StitchCraft Studio application is a working example of the dual-layer architecture:

- **Build-Time:** Created by Claude Code agents (me!)
- **Runtime:** Embedded AI agents in `src/main/java/com/stitchcraft/studio/agent/`

## 🚀 How to Use This Documentation

### Path 1: I Want to Learn About the Architecture

1. Open `docs/dual-layer-architecture-guide.html` in a browser
2. Read sections: Overview, Architecture, Build Orchestrator, Runtime Agents
3. Review the diagrams and code examples
4. Check out Best Practices section

### Path 2: I Want to Build My Own Application

1. Read `docs/dual-layer-architecture-guide.html` (Overview + Setup sections)
2. Choose your provider:
   - **AWS Bedrock** → Follow "Setup: AWS Bedrock" section
   - **Claude API** → Follow "Setup: Claude API" section
3. Go to `build-orchestrator/`
4. Copy and customize `config/spring-boot-example.json` or `config/react-app-example.json`
5. Run orchestrator:
   ```bash
   python orchestrator.py config/my-project.json --provider bedrock
   ```
6. Review generated code in `output/my-project/`

### Path 3: I Want to Understand This Project (StitchCraft Studio)

1. Read `agents.md` - Runtime agent architecture
2. Read `skills.md` - Agent skill definitions
3. Read `BUILD_COMPLETE.md` - How this project was built
4. Explore `.claude/runtime-workflows/` - Agent workflow definitions
5. Check `src/main/java/com/stitchcraft/studio/agent/` - Runtime agent code

## 📁 File Structure Overview

```
stitchcraft-studio/
│
├── docs/
│   └── dual-layer-architecture-guide.html    ⭐ Main Documentation (Open in Browser)
│
├── build-orchestrator/                        ⭐ Build Tool
│   ├── orchestrator.py                        ⭐ Main Coordinator
│   ├── config/
│   │   ├── spring-boot-example.json          ⭐ Spring Boot Template
│   │   └── react-app-example.json            ⭐ React Template
│   ├── requirements.txt
│   └── README.md
│
├── .claude/
│   ├── settings.json                          MCP Configuration
│   └── runtime-workflows/                     Agent Workflow Definitions
│       ├── inventory-workflow.md
│       ├── order-workflow.md
│       ├── design-workflow.md
│       ├── reporting-workflow.md
│       └── customer-workflow.md
│
├── src/main/java/com/stitchcraft/studio/
│   └── agent/                                 Runtime Agent Implementation
│       ├── AgentOrchestrator.java            Main Coordinator
│       ├── ClaudeApiClient.java              Claude API Client
│       ├── AgentTask.java
│       └── AgentResult.java
│
├── agents.md                                  ⭐ Runtime Agent Architecture
├── skills.md                                  ⭐ Agent Skills Definition
├── BUILD_COMPLETE.md                          Build Process Documentation
├── IMPLEMENTATION_PLAN.md                     Original Architecture Plan
└── RUNTIME_AGENTS_SETUP.md                    Runtime Setup Guide
```

## 🎓 Key Concepts Explained

### What is "Dual-Layer"?

**Layer 1: Build-Time Agents**
- AI agents that **generate code** during development
- Coordinated by Build Orchestrator
- Call Claude API/Bedrock to create files
- Run once to bootstrap your application
- **Example:** The orchestrator generates all your Spring Boot controllers, services, and models

**Layer 2: Runtime Agents**
- AI agents **embedded in your application**
- Provide intelligence while app is running
- Call Claude API/Bedrock for dynamic insights
- Accessible via API endpoints
- **Example:** Your app has an `/api/agents/inventory-check` endpoint that analyzes stock levels

### Why is this Powerful?

**Traditional Development:**
```
Developer → Writes Code → Application
```

**Dual-Layer Approach:**
```
Developer → Configures JSON → Build Orchestrator → Generates Application (with Runtime Agents)
                                     ↓
                            Application → Runtime Agents → Intelligent Features
```

**Benefits:**
- ✅ 10x faster initial development (agents generate boilerplate)
- ✅ Built-in intelligence (runtime agents provide smart features)
- ✅ Consistent quality (agents follow best practices)
- ✅ Repeatable (same process for every project)

## 🔧 Setup Options

### Option 1: AWS Bedrock (Recommended for Enterprise)

**Pros:**
- Enterprise security and compliance
- Unified AWS billing
- Better for regulated industries
- VPC endpoints available
- AWS support

**Setup:**
1. Enable Claude models in Bedrock console (us-east-1)
2. Configure IAM permissions (see guide for policy)
3. Set AWS credentials
4. Use provider: "bedrock" in config

**Cost:** Same as Claude API ($3/$15 per million tokens for Sonnet)

### Option 2: Claude API (Anthropic Direct)

**Pros:**
- Simpler setup (just API key)
- Latest features first
- Prompt caching built-in
- Good for startups/individuals

**Setup:**
1. Get API key from console.anthropic.com
2. Set ANTHROPIC_API_KEY environment variable
3. Use provider: "claude-api" in config

**Cost:** $3/$15 per million tokens for Sonnet

### Option 3: Mock (Testing Only)

**Pros:**
- Free
- No API keys needed
- Test orchestrator flow

**Cons:**
- Generates placeholder code only

**Setup:**
Use provider: "mock" in config

## 📊 Cost Estimates

### Build-Time Costs

Generating a Spring Boot application:
- **Small project** (5 classes, database schema): ~50K tokens = **$0.75**
- **Medium project** (20 classes, frontend, tests): ~200K tokens = **$3.00**
- **Large project** (100+ classes, full-stack): ~1M tokens = **$15.00**

**One-time cost per project**

### Runtime Costs

Using runtime agents in production:
- **Simple agent call** (inventory check): ~500 tokens = **$0.002**
- **Complex agent call** (business report): ~2000 tokens = **$0.008**
- **Typical monthly usage** (1000 agent calls): ~1M tokens = **$15.00**

**Ongoing cost** - Enable caching to reduce by 90%

## 🎯 Next Steps

### Step 1: Review the Documentation
```bash
open docs/dual-layer-architecture-guide.html
```

Read the sections relevant to you:
- Everyone: Overview & Architecture
- Want AWS: Setup: AWS Bedrock
- Want Claude API: Setup: Claude API
- Building Spring Boot: Example: Spring Boot
- Building React: Example: React App

### Step 2: Set Up Your Provider

Choose Bedrock or Claude API and follow setup instructions in the guide.

### Step 3: Try the Build Orchestrator

```bash
cd build-orchestrator
pip install -r requirements.txt

# Customize config
cp config/spring-boot-example.json config/my-first-project.json
# Edit config/my-first-project.json

# Run orchestrator (using mock to start)
python orchestrator.py config/my-first-project.json --provider mock

# Check output
ls -la output/my-first-project/
```

### Step 4: Explore This Project

This StitchCraft Studio is a real example:
- Check `src/main/java/com/stitchcraft/studio/agent/` for runtime agents
- Read `skills.md` to see agent definitions
- Look at `.claude/runtime-workflows/` for agent logic
- Run the app and test agents: http://localhost:8080

### Step 5: Build Your Own

1. Create your project config JSON
2. Run orchestrator with real provider (Bedrock or Claude API)
3. Review generated code
4. Customize and extend
5. Deploy with runtime agents enabled

## 📚 Additional Resources

### Documentation Files
- `agents.md` - Complete runtime agent architecture
- `skills.md` - Agent skill definitions and prompts
- `RUNTIME_AGENTS_SETUP.md` - Setup guide for runtime agents
- `BUILD_COMPLETE.md` - Build completion summary
- `IMPLEMENTATION_PLAN.md` - Original architecture plan

### Example Code
- `src/main/java/com/stitchcraft/studio/agent/` - Runtime agent implementation
- `.claude/runtime-workflows/` - Agent workflow definitions
- `build-orchestrator/orchestrator.py` - Build coordinator

### External Links
- [Claude API Docs](https://docs.anthropic.com/claude)
- [AWS Bedrock Docs](https://docs.aws.amazon.com/bedrock/)
- [MCP Protocol](https://modelcontextprotocol.io/)

## ❓ FAQ

**Q: Who coordinates the build-time agents?**
A: The `build-orchestrator/orchestrator.py` Python script. It reads your JSON config and calls Claude API/Bedrock to generate code.

**Q: Can I use this with other frameworks besides Spring Boot?**
A: Yes! Configure `project_type` in your JSON. Examples provided for Spring Boot, React, and Node.js. You can add more project types by extending the orchestrator.

**Q: Do runtime agents require MCP?**
A: No, but MCP makes them much more powerful by giving agents direct database access. Runtime agents work without MCP - they just won't be able to query your database directly.

**Q: Can I use this in production?**
A: Yes! Both build-time (one-time code generation) and runtime agents (ongoing intelligence) are production-ready. Many companies use similar architectures.

**Q: What about costs?**
A: Build-time is one-time (typically $1-15 per project). Runtime costs depend on usage but can be reduced 90% with caching. See Cost Estimates section above.

**Q: Can I customize the generated code?**
A: Absolutely! The orchestrator generates a starting point. You should review, customize, and extend the code for your specific needs.

## 🤝 Support

- **Documentation Issues:** Review `docs/dual-layer-architecture-guide.html` troubleshooting section
- **Orchestrator Issues:** Check `build-orchestrator/README.md`
- **Runtime Agent Issues:** See `RUNTIME_AGENTS_SETUP.md`

---

**You now have everything you need to build applications with dual-layer multi-agent architecture!**

Start with the main documentation (`docs/dual-layer-architecture-guide.html`) and work through the examples. Good luck! 🚀
