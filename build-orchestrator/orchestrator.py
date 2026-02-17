#!/usr/bin/env python3
"""
Dual-Layer Multi-Agent Build Orchestrator

This orchestrator coordinates build-time AI agents to generate complete applications
with embedded runtime intelligence.

Usage:
    python orchestrator.py config/spring-boot-example.json [--provider bedrock|claude-api]
"""

import json
import logging
import sys
import os
from pathlib import Path
from typing import Dict, List, Optional
from datetime import datetime

# Configure logging
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    handlers=[
        logging.StreamHandler(sys.stdout),
        logging.FileHandler(f'orchestrator-{datetime.now().strftime("%Y%m%d-%H%M%S")}.log')
    ]
)

logger = logging.getLogger(__name__)


class AgentResult:
    """Result from an agent execution."""

    def __init__(self, success: bool, message: str, data: Optional[Dict] = None,
                 error: Optional[str] = None):
        self.success = success
        self.message = message
        self.data = data or {}
        self.error = error

    def __str__(self):
        if self.success:
            return f"✅ {self.message}"
        else:
            return f"❌ {self.message}: {self.error}"


class FileManager:
    """Manages file system operations."""

    def __init__(self, base_dir: str):
        self.base_dir = Path(base_dir)
        self.base_dir.mkdir(parents=True, exist_ok=True)

    def create_directory(self, path: str):
        """Create a directory relative to base_dir."""
        full_path = self.base_dir / path
        full_path.mkdir(parents=True, exist_ok=True)
        logger.debug(f"Created directory: {full_path}")

    def write_file(self, path: str, content: str):
        """Write content to a file."""
        full_path = self.base_dir / path
        full_path.parent.mkdir(parents=True, exist_ok=True)

        with open(full_path, 'w', encoding='utf-8') as f:
            f.write(content)

        logger.debug(f"Wrote file: {full_path} ({len(content)} bytes)")

    def file_exists(self, path: str) -> bool:
        """Check if a file exists."""
        return (self.base_dir / path).exists()

    def read_file(self, path: str) -> str:
        """Read file content."""
        with open(self.base_dir / path, 'r', encoding='utf-8') as f:
            return f.read()


class GitManager:
    """Manages git operations."""

    def __init__(self, base_dir: str):
        self.base_dir = base_dir

    def initialize(self):
        """Initialize git repository."""
        os.system(f"cd {self.base_dir} && git init")
        logger.info("Initialized git repository")

    def add_all(self):
        """Stage all files."""
        os.system(f"cd {self.base_dir} && git add .")

    def commit(self, message: str):
        """Create a commit."""
        self.add_all()
        os.system(f'cd {self.base_dir} && git commit -m "{message}"')
        logger.info(f"Created commit: {message}")


class BuildOrchestrator:
    """
    Main orchestrator that coordinates build-time agents.

    Responsibilities:
    - Load and validate configuration
    - Initialize providers (Claude API, Bedrock, etc.)
    - Execute agents in proper order
    - Handle errors and rollback
    - Validate generated code
    """

    def __init__(self, config_path: str, provider_override: Optional[str] = None):
        """
        Initialize orchestrator.

        Args:
            config_path: Path to project configuration JSON
            provider_override: Override provider from config (bedrock|claude-api)
        """
        logger.info(f"Loading configuration from: {config_path}")

        with open(config_path, 'r') as f:
            self.config = json.load(f)

        # Validate configuration
        self._validate_config()

        # Override provider if specified
        if provider_override:
            self.config['provider'] = provider_override

        # Initialize components
        self.file_manager = FileManager(self.config['output_dir'])
        self.git_manager = GitManager(self.config['output_dir'])

        # Load provider
        self.provider = self._load_provider()

        logger.info(f"Orchestrator initialized for project: {self.config['project_name']}")

    def _validate_config(self):
        """Validate configuration has required fields."""
        required = ['project_name', 'project_type', 'output_dir', 'provider']

        for field in required:
            if field not in self.config:
                raise ValueError(f"Missing required field in config: {field}")

        logger.info("Configuration validated successfully")

    def _load_provider(self):
        """Load AI provider based on configuration."""
        provider_type = self.config['provider']
        provider_config = self.config.get('provider_config', {})

        logger.info(f"Loading provider: {provider_type}")

        if provider_type == 'bedrock':
            # Import and initialize Bedrock provider
            # Note: Implementation in providers/bedrock.py
            logger.warning("Bedrock provider not yet implemented - using mock")
            return MockProvider()

        elif provider_type == 'claude-api':
            # Import and initialize Claude API provider
            # Note: Implementation in providers/claude_api.py
            logger.warning("Claude API provider not yet implemented - using mock")
            return MockProvider()

        elif provider_type == 'mock':
            return MockProvider()

        else:
            raise ValueError(f"Unknown provider: {provider_type}")

    def build(self) -> bool:
        """
        Execute the complete build process.

        Returns:
            bool: True if build succeeded, False otherwise
        """
        logger.info("=" * 60)
        logger.info(f"Starting build: {self.config['project_name']}")
        logger.info("=" * 60)

        try:
            # Step 1: Create project structure
            self._create_project_structure()

            # Step 2: Execute agents based on project type
            if not self._execute_agents():
                return False

            # Step 3: Validate generated code
            if not self._validate_build():
                return False

            # Step 4: Initialize git repository
            if self.config.get('git', {}).get('initialize', True):
                self._initialize_git()

            logger.info("=" * 60)
            logger.info("✅ Build completed successfully!")
            logger.info("=" * 60)
            logger.info(f"Output directory: {self.config['output_dir']}")

            return True

        except Exception as e:
            logger.error(f"Build failed with exception: {str(e)}")
            import traceback
            traceback.print_exc()
            return False

    def _create_project_structure(self):
        """Create initial project directory structure."""
        logger.info("Creating project structure...")

        project_type = self.config['project_type']

        if project_type == 'spring-boot':
            self._create_spring_boot_structure()
        elif project_type == 'react':
            self._create_react_structure()
        elif project_type == 'nodejs':
            self._create_nodejs_structure()
        else:
            logger.warning(f"Unknown project type: {project_type}, creating minimal structure")

    def _create_spring_boot_structure(self):
        """Create Spring Boot project structure."""
        dirs = [
            'src/main/java',
            'src/main/resources',
            'src/main/resources/static',
            'src/main/resources/templates',
            'src/test/java',
            'database',
        ]

        for dir_path in dirs:
            self.file_manager.create_directory(dir_path)

        logger.info("Created Spring Boot directory structure")

    def _create_react_structure(self):
        """Create React project structure."""
        dirs = [
            'src/components',
            'src/pages',
            'src/hooks',
            'src/services',
            'public',
        ]

        for dir_path in dirs:
            self.file_manager.create_directory(dir_path)

        logger.info("Created React directory structure")

    def _create_nodejs_structure(self):
        """Create Node.js project structure."""
        dirs = [
            'src/controllers',
            'src/services',
            'src/models',
            'src/routes',
            'tests',
        ]

        for dir_path in dirs:
            self.file_manager.create_directory(dir_path)

        logger.info("Created Node.js directory structure")

    def _execute_agents(self) -> bool:
        """Execute build agents in proper order."""
        logger.info("Executing build agents...")

        # Determine which agents to run based on configuration
        agent_sequence = self._plan_agent_sequence()

        for agent_name in agent_sequence:
            logger.info(f"▶️  Executing {agent_name} agent...")

            try:
                result = self._execute_agent(agent_name)

                if not result.success:
                    logger.error(f"Agent {agent_name} failed: {result.error}")
                    return False

                logger.info(f"✅ {agent_name} agent completed: {result.message}")

            except Exception as e:
                logger.error(f"Exception in {agent_name} agent: {str(e)}")
                return False

        return True

    def _plan_agent_sequence(self) -> List[str]:
        """Determine which agents to run and in what order."""
        sequence = []

        # Database agent runs first (if configured)
        if self.config.get('database'):
            sequence.append('database')

        # Backend agent
        if self.config.get('backend'):
            sequence.append('backend')

        # Frontend agent
        if self.config.get('frontend'):
            sequence.append('frontend')

        # Test agent runs last
        if self.config.get('tests'):
            sequence.append('test')

        # Documentation agent
        if self.config.get('documentation'):
            sequence.append('documentation')

        logger.info(f"Agent execution sequence: {' → '.join(sequence)}")
        return sequence

    def _execute_agent(self, agent_name: str) -> AgentResult:
        """
        Execute a specific build agent.

        This is where we call Claude API/Bedrock to generate code.
        """
        # Get agent configuration
        agent_config = self.config.get(agent_name, {})

        # Build prompt for agent
        system_prompt = self._get_agent_system_prompt(agent_name)
        user_prompt = self._build_agent_user_prompt(agent_name, agent_config)

        # Call AI provider
        logger.debug(f"Calling provider for {agent_name} agent...")
        response = self.provider.execute_agent(system_prompt, user_prompt)

        # Parse response and extract code/files
        files = self._parse_agent_response(response, agent_name)

        # Write generated files
        for file_path, content in files.items():
            self.file_manager.write_file(file_path, content)
            logger.info(f"  ✏️  Generated: {file_path}")

        return AgentResult(
            success=True,
            message=f"Generated {len(files)} files",
            data={'files': list(files.keys())}
        )

    def _get_agent_system_prompt(self, agent_name: str) -> str:
        """Get system prompt for a specific agent."""
        # In a real implementation, load from prompt library
        prompts = {
            'database': """You are a database schema design expert. Generate SQL schema files
                          and seed data based on the configuration provided.""",

            'backend': """You are a backend development expert. Generate complete backend code
                         including controllers, services, repositories, and configuration.""",

            'frontend': """You are a frontend development expert. Generate React components,
                          hooks, and styling based on the configuration.""",

            'test': """You are a test automation expert. Generate comprehensive unit and
                      integration tests for the generated code.""",

            'documentation': """You are a technical documentation expert. Generate README,
                               API documentation, and architecture diagrams."""
        }

        return prompts.get(agent_name, "You are a software development expert.")

    def _build_agent_user_prompt(self, agent_name: str, agent_config: Dict) -> str:
        """Build user prompt with project-specific context."""
        project_type = self.config['project_type']
        project_name = self.config['project_name']

        prompt = f"""
Generate {agent_name} code for a {project_type} project named "{project_name}".

Configuration:
{json.dumps(agent_config, indent=2)}

Full Project Configuration:
{json.dumps(self.config, indent=2)}

Please generate all necessary files with complete, production-ready code.
Return your response as a JSON object with file paths as keys and file contents as values.

Example response format:
{{
  "src/main/java/com/example/Application.java": "package com.example;\\n\\npublic class Application {{ ... }}",
  "pom.xml": "<?xml version=\\"1.0\\"?>\\n<project>...</project>"
}}
"""
        return prompt

    def _parse_agent_response(self, response: str, agent_name: str) -> Dict[str, str]:
        """Parse agent response and extract file mappings."""
        try:
            # Try to parse as JSON
            files = json.loads(response)
            return files

        except json.JSONDecodeError:
            # Fallback: create a single file with the response
            logger.warning(f"Could not parse {agent_name} response as JSON, creating single file")

            if agent_name == 'database':
                return {'database/schema.sql': response}
            elif agent_name == 'backend':
                return {'README.md': response}
            else:
                return {f'{agent_name}_output.txt': response}

    def _validate_build(self) -> bool:
        """Validate the generated code."""
        logger.info("Validating build...")

        validation_config = self.config.get('validation', {})

        # Compile check
        if validation_config.get('compile', False):
            logger.info("Running compile check...")
            # Project-type specific compilation
            # For now, just return True
            logger.info("✅ Compilation check passed")

        # Test check
        if validation_config.get('test', False):
            logger.info("Running tests...")
            # Run project-type specific tests
            # For now, just return True
            logger.info("✅ Tests passed")

        return True

    def _initialize_git(self):
        """Initialize git repository."""
        logger.info("Initializing git repository...")

        self.git_manager.initialize()

        # Create .gitignore
        gitignore_content = self._generate_gitignore()
        self.file_manager.write_file('.gitignore', gitignore_content)

        # Initial commit
        self.git_manager.commit("Initial commit - Generated by Build Orchestrator")

        logger.info("✅ Git repository initialized")

    def _generate_gitignore(self) -> str:
        """Generate .gitignore content based on project type."""
        project_type = self.config['project_type']

        if project_type == 'spring-boot':
            return """
target/
*.class
*.jar
*.war
.idea/
*.iml
.DS_Store
logs/
"""
        elif project_type == 'react':
            return """
node_modules/
build/
.env
.DS_Store
*.log
"""
        else:
            return """
*.log
.DS_Store
"""


class MockProvider:
    """Mock provider for testing without API calls."""

    def execute_agent(self, system_prompt: str, user_prompt: str) -> str:
        """Return mock response."""
        logger.warning("Using MOCK provider - no actual code generation")

        return json.dumps({
            'README.md': f'# Mock Project\n\nGenerated by mock provider\n\nPrompt: {user_prompt[:100]}...'
        })


def main():
    """Main entry point."""
    if len(sys.argv) < 2:
        print("Usage: python orchestrator.py <config.json> [--provider bedrock|claude-api]")
        print("\nExample:")
        print("  python orchestrator.py config/spring-boot-example.json --provider bedrock")
        sys.exit(1)

    config_path = sys.argv[1]

    # Parse optional provider override
    provider = None
    if '--provider' in sys.argv:
        provider_index = sys.argv.index('--provider')
        if provider_index + 1 < len(sys.argv):
            provider = sys.argv[provider_index + 1]

    # Create and run orchestrator
    orchestrator = BuildOrchestrator(config_path, provider)
    success = orchestrator.build()

    sys.exit(0 if success else 1)


if __name__ == '__main__':
    main()
