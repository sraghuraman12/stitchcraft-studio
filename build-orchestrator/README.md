# Build Orchestrator for Dual-Layer Multi-Agent Architecture

Automatically generate complete applications with embedded runtime AI agents using Claude (via API or AWS Bedrock).

## Quick Start

### 1. Install Dependencies

```bash
pip install -r requirements.txt
```

### 2. Configure Your Project

Create a configuration file (or use an example):

```bash
cp config/spring-boot-example.json config/my-project.json
# Edit config/my-project.json with your settings
```

### 3. Set Up Provider

**Option A: AWS Bedrock**
```bash
# Configure AWS CLI
aws configure

# Or set environment variables
export AWS_REGION=us-east-1
export AWS_PROFILE=default
```

**Option B: Claude API**
```bash
# Get API key from https://console.anthropic.com/
export ANTHROPIC_API_KEY=sk-ant-your-key-here
```

### 4. Run Orchestrator

```bash
# Using Bedrock
python orchestrator.py config/my-project.json --provider bedrock

# Using Claude API
python orchestrator.py config/my-project.json --provider claude-api

# Using mock (for testing)
python orchestrator.py config/my-project.json --provider mock
```

### 5. Review Generated Code

```bash
cd output/my-project
ls -la
```

## Configuration

### Project Types

- `spring-boot` - Java Spring Boot application
- `react` - React frontend application
- `nodejs` - Node.js backend API
- `fullstack` - Combined frontend + backend

### Configuration Schema

See `config/spring-boot-example.json` for a complete example.

Required fields:
- `project_name` - Name of your project
- `project_type` - Type of project to generate
- `output_dir` - Where to create the project
- `provider` - AI provider (bedrock, claude-api, mock)
- `provider_config` - Provider-specific settings

Optional sections:
- `backend` - Backend configuration
- `frontend` - Frontend configuration
- `database` - Database schema
- `runtime_agents` - Runtime AI agents to embed
- `tests` - Testing configuration
- `documentation` - Docs to generate
- `git` - Git initialization
- `validation` - Build validation

### Runtime Agents

Configure agents that will be embedded in your application:

```json
{
  "backend": {
    "runtime_agents": {
      "enabled": true,
      "provider": "bedrock",
      "mcp": {
        "enabled": true,
        "servers": ["postgresql", "filesystem"]
      },
      "agents": [
        {
          "name": "analytics",
          "description": "Business analytics and reporting",
          "operations": ["generate_report", "analyze_trends"]
        }
      ]
    }
  }
}
```

## Examples

### Example 1: Spring Boot Inventory System

```bash
python orchestrator.py config/spring-boot-example.json --provider bedrock
cd output/my-spring-app
mvn spring-boot:run
```

### Example 2: React Dashboard

```bash
python orchestrator.py config/react-app-example.json --provider claude-api
cd output/my-react-dashboard
npm install
npm start
```

## Architecture

```
orchestrator.py (Main Coordinator)
    ↓
Reads config JSON
    ↓
Initializes Provider (Bedrock/Claude API)
    ↓
Executes Agents in Sequence:
    - Database Agent (schema, migrations)
    - Backend Agent (controllers, services, etc.)
    - Frontend Agent (components, pages)
    - Test Agent (unit, integration tests)
    - Documentation Agent (README, API docs)
    ↓
Validates Generated Code
    ↓
Initializes Git Repository
    ↓
Complete Application with Runtime Agents
```

## Providers

### AWS Bedrock

**Setup:**
1. Enable Claude models in Bedrock console
2. Configure IAM permissions
3. Set AWS credentials

**Configuration:**
```json
{
  "provider": "bedrock",
  "provider_config": {
    "region": "us-east-1",
    "model_id": "anthropic.claude-3-5-sonnet-20241022-v2:0"
  }
}
```

### Claude API

**Setup:**
1. Get API key from https://console.anthropic.com/
2. Set environment variable

**Configuration:**
```json
{
  "provider": "claude-api",
  "provider_config": {
    "api_key": "${ANTHROPIC_API_KEY}",
    "model": "claude-sonnet-4-5-20250929"
  }
}
```

## Troubleshooting

### Orchestrator fails with authentication error

**Bedrock:**
```bash
# Check AWS credentials
aws sts get-caller-identity

# Check Bedrock access
aws bedrock list-foundation-models --region us-east-1
```

**Claude API:**
```bash
# Verify API key is set
echo $ANTHROPIC_API_KEY
```

### Generated code has errors

Enable validation in config:
```json
{
  "validation": {
    "compile": true,
    "test": true
  }
}
```

### Costs are high

Use Haiku for simple tasks:
```json
{
  "provider_config": {
    "model_id": "anthropic.claude-3-haiku-20240307-v1:0"
  }
}
```

## Documentation

- [Complete Architecture Guide](../docs/dual-layer-architecture-guide.html) - Open in browser
- [Configuration Schema](config/schema.json) - JSON schema for validation
- [AWS Bedrock Setup](../docs/bedrock-setup.md)
- [Claude API Setup](../docs/claude-api-setup.md)

## Contributing

1. Create new agent in `agents/` directory
2. Register in orchestrator
3. Add configuration schema
4. Test with mock provider
5. Submit PR

## License

MIT

## Support

- Documentation: See `docs/dual-layer-architecture-guide.html`
- Issues: GitHub Issues
- Questions: Discussions

---

**Built with AI for AI** - This orchestrator was itself designed by Claude to help you build applications with Claude.
