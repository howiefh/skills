---
name: spock-test
description: Create Spock-based tests with smart strategy selection, auto-execution, and self-correction. Defaults to Deep Integration Testing for business components and Unit Testing for Utils. Supports explicit strategy overrides and Maven-based execution loop.
---

# Spock Test Creator

This skill generates Spock tests for Java/Groovy projects and includes a **Verification Loop** to execute, analyze, and fix tests automatically.

## Workflow

1.  **Environment Discovery**: Check for `test-guide.md` in the project root.
    - If missing: Scan project structure (test density, base classes), generate `test-guide.md`, and **WAIT FOR USER CONFIRMATION**.
    - If present: Read `test-guide.md` to understand the testing infrastructure.
    - Reference: [`@/references/phase0_environment_discovery.md`](references/phase0_environment_discovery.md)
2.  **Select Strategy**: Determine whether to generate a Unit Test or an Integration Test based on component type.
    - Reference: [`@/references/strategies.md`](references/strategies.md)
3.  **Generate Test Code**: Create the Spock test class.
    - **CRITICAL: DO NOT WRITE CODE YET.**
    - You **MUST** read the selected strategy reference file **BEFORE** generating any code. It contains mandatory rules for dependency analysis and mocking.
    - **Integration Test**: Read [`@/references/phase1_integration_generation.md`](references/phase1_integration_generation.md)
    - **Unit Test**: Read [`@/references/phase1_unit_generation.md`](references/phase1_unit_generation.md)
    - Templates:
        - Integration Test: [`@/assets/TargetFacadeImplTest.groovy`](assets/TargetFacadeImplTest.groovy)
        - Unit Test: [`@/assets/TargetUtilTest.groovy`](assets/TargetUtilTest.groovy)
4.  **Verify & Fix**: **MANDATORY**: You **MUST** read and follow [`@/references/phase2_verification.md`](references/phase2_verification.md) to execute the test. Do NOT invent your own Maven command.
    - Reference: [`@/references/phase2_verification.md`](references/phase2_verification.md)

## Quick Reference

- **Integration Testing**: For Dubbo/JSF, MQ, Job, Controller, Service. Loads Spring Context (Configured via `test-guide.md`). Mocks only *external* boundaries (RPC/MQ). Reference: [`@/references/phase1_integration_generation.md`](references/phase1_integration_generation.md)
- **Unit Testing**: For Utils, Helpers. No Spring Context. Reference: [`@/references/phase1_unit_generation.md`](references/phase1_unit_generation.md)