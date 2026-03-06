---
name: spock-test
description: Create Spock-based tests with smart strategy selection, auto-execution, and self-correction. Defaults to Deep Integration Testing for business components and Unit Testing for Utils. Supports explicit strategy overrides and Maven-based execution loop.
---

# Spock Test Creator

This skill generates Spock tests for Java/Groovy projects and includes a **Verification Loop** to execute, analyze, and fix tests automatically.

## Workflow

0.  **Environment Discovery**: Check for `test-guide.md` in the project root.
    - If missing: Scan project structure (test density, base classes), generate `test-guide.md`, and **WAIT FOR USER CONFIRMATION**.
    - If present: Read `test-guide.md` to understand the testing infrastructure.
    - Reference: [`@/references/phase0-environment-discovery.md`](references/phase0-environment-discovery.md)
1.  **Select Strategy**: Determine whether to generate a Unit Test or an Integration Test based on component type.
    - Reference: [`@/references/strategies.md`](references/strategies.md)
2.  **Generate Test Code**: Create the Spock test class.
    - **CRITICAL: DO NOT WRITE CODE YET.**
    - You **MUST** read the selected strategy reference file **BEFORE** generating any code. It contains mandatory rules for dependency analysis and mocking.
    - **Integration Test**: Read [`@/references/phase1-integration-generation.md`](references/phase1-integration-generation.md)
    - **Unit Test**: Read [`@/references/phase1-unit-generation.md`](references/phase1-unit-generation.md)
    - Templates:
        - Integration Test: [`@/assets/integration-test.groovy`](assets/integration-test.groovy)
        - Unit Test: [`@/assets/unit-test.groovy`](assets/unit-test.groovy)
3.  **Verify & Fix**: **MANDATORY**: You **MUST** read and follow [`@/references/phase2-verification.md`](references/phase2-verification.md) to execute the test. Do NOT invent your own Maven command.
    - Reference: [`@/references/phase2-verification.md`](references/phase2-verification.md)

## Quick Reference

- **Integration Testing**: For JSF, JMQ, Job, Controller, Service. Loads Spring Context (Configured via `test-guide.md`). Mocks only *external* boundaries (RPC/MQ). Reference: [`@/references/phase1-integration-generation.md`](references/phase1-integration-generation.md)
- **Unit Testing**: For Utils, Helpers. No Spring Context. Reference: [`@/references/phase1-unit-generation.md`](references/phase1-unit-generation.md)