# Strategies & Decision Flow

## Decision Flow: Which Strategy to Use?

1.  **Check User Intent**:
    - Did the user explicitly ask for "Unit Test" or "Integration Test"? -> **Follow User**.
2.  **Analyze Component Type**:
    - **Integration Test**: JSF Implementations, JMQ Consumers, Job Handlers, Spring MVC Controllers, Services.
    - **Unit Test**: Utility classes, Helper classes, POJO logic.
    - *Ambiguous?* -> **Ask User**.

## 1. Integration Testing Strategy (Default for Business Components)
- **Concept**: Test the real business flow with minimal mocking.
- **Context**: Loads full Spring Context (`@SpockBaseTest`).
- **Dependency Handling (Deep Mocking)**:
    - **Internal Dependencies (Service, Manager, DAO)**: **NEVER MOCK**. Let real logic execute to verify orchestration.
    - **External Dependencies (RPC, HTTP, MQ)**: **MOCK ONLY**. Use `@SpringBean` to mock system boundaries.
    - **Implementation Rule**: If `Facade` -> depends on `Service` -> depends on `RpcClient`:
        - Inject `Facade` as real beans (`@Autowired`).
        - Mock `RpcClient` with `@SpringBean` in the test class.
        - *Crucial*: You **MUST** recursively inspect internal dependencies to find and mock these deep external boundaries.
- **Database**: Connects to H2 in-memory database using real DAOs.

## 2. Unit Testing Strategy (Default for Utils)
- **Concept**: Isolate and test pure logic.
- **Context**: **NO Spring Context**.
- **Dependency Handling**: Use Spock's `Mock()` only if absolutely necessary.

## 3. Common Pitfalls

**Environment Issues vs. Strategy**:
When Spring context loading fails (e.g., due to JSF/RPC config or missing beans), this is an **environment/configuration problem**, NOT a reason to switch to Unit Testing.
- **Correct Action**: Fix `schema.sql`, `data.sql`, or Spring configuration.
- **Wrong Action**: Changing the strategy to Unit Test or mocking internal services to bypass the error.