# Phase 1: Integration Test Generation

## Purpose
Generate deep integration tests for business components (Dubbo/JSF, MQ, Job, Controller, Service) with Spring context and realistic dependency handling.

## Reference Template
[`@/assets/TargetFacadeImplTest.groovy`](../assets/TargetFacadeImplTest.groovy)

## Generation Steps

### 0. Load Environment Context (CRITICAL)
1. **Read `test-guide.md`**:
   - Ensure the file exists and has been confirmed by the user.
   - **Read Project Boundaries Section**: Note the External/Internal boundaries for this project.
2. **Extract Configuration**:
   - **Test Source Root**: Where to save the generated test file.
   - **Base Test Class**: The class/annotation to extend/use (e.g., `@SpockBaseTest`).
   - **Data Script Directory**: Where to save the SQL data file.

### 1. Analyze Method Signatures & DTOs (CRITICAL)
- You **MUST** inspect the source code of all Request and Response classes used in the method signatures
- **USE AVAILABLE TOOLS**:
  - Use file search or code navigation tools to find the definition of Request/Response classes
  - Read the content and identify all fields (name, type)
  - **DO NOT GUESS**: Only use fields that actually exist in the DTOs found via these tools

### 2. Dependency Analysis & Mocking Plan (MANDATORY)
**STOP! Before writing any test code, you MUST create a Dependency Analysis Table.**

1.  **List Candidates**: Scan all fields in the class under test.
2.  **Recursive Check**: For each Internal Dependency (Service/Manager), scan *its* fields too.
3.  **Apply Checklist**: You **MUST** read and use [`@/references/mocking_checklist.md`](../references/mocking_checklist.md) to decide for each field.
4.  **Output Table**: You **MUST** output this table in your thought process:

| Field Name | Component Type | Source Location | Decision | Reason |
| :--- | :--- | :--- | :--- | :--- |
| `userMapper` | DAO | `src/main/java/...` | **DO NOT Mock** | Internal DAO, use H2. |
| `orderService` | Service | `src/main/java/...` | **DO NOT Mock** | Internal Service, test orchestration. |
| `rpcClient` | RPC Interface | `jar dependency` | **@SpringBean** | External System Boundary. |

**Review Rule**: If you see `@SpringBean` next to a "Service" or "Manager", **YOU ARE WRONG**. DO NOT Mock it immediately.

### 3. Prepare Database
- **Schema**: Refer to the **Schema File Path** defined in `test-guide.md`. Ensure required tables exist.
- **Data**: Generate a specific data file `data_[target_module].sql` (e.g., `data_user.sql`).
  - **Location**: Save this file in the **Data Script Directory** defined in `test-guide.md`.
  - **Content**: Generate `INSERT IGNORE` statements matching your test scenarios.
- **Consistency**: The data in `data_[target_module].sql` **MUST** match the data expected in your Spock `where` blocks

### 4. Construct Test Class
- **Location**: Save the test file in `[Test Source Root]/[PackagePath]/`.
- **Annotation**: Use the **Base Test Class** defined in `test-guide.md` (Do NOT default to `@SpockBaseTest` unless specified).
- **Subject**: Annotate with `@Subject`.
- **Test Data**: Add `@Sql(scripts = "classpath:[RelativePathTo]/data_[target_module].sql")`.
  - *Note*: Calculate the correct classpath based on the **Data Script Directory**.
- **Dependencies**:
  - **Implement the decisions from Step 2**.
  - Inject target class with `@Autowired`.
  - Mock external boundaries with `@SpringBean`.
- **Structure**: Use `where:` block for data-driven testing

### 5. Dependency Handling Examples

**Example: Facade -> Service -> RpcClient**
```groovy
@SpringBootTest
@Subject(FacadeImpl)
class FacadeImplSpec extends Specification {
    
    @Autowired
    FacadeImpl facade  // Real bean - executes real logic
    
    @SpringBean
    RpcClient rpcClient = Mock()  // Mock external boundary
    
    @SpringBean
    MqProducer mqProducer = Mock()  // Mock external boundary
    
    // Service is NOT mocked - let it execute real logic
}
```

### 6. Best Practices
- Load full Spring context for realistic testing
- Only mock external system boundaries (RPC, HTTP, MQ)
- Never mock internal business logic (Service, Manager, DAO)
- Use H2 in-memory database with real DAOs
- Ensure test data consistency between SQL and `where` blocks