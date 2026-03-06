# Phase 0: Environment Discovery

## Purpose
To ensure generated tests align with the project's physical structure (Maven modules) and logical conventions.

## Protocol

### 1. Check `test-guide.md`
- **Action**: Check if `test-guide.md` exists in the workspace root.

### 2. If `test-guide.md` DOES NOT Exist (Discovery Mode)
You must scan the project, generate a draft, and **ASK THE USER TO CONFIRM**.

#### Step A: Determine Test Module Strategy (DENSITY SCAN)
- **Goal**: Decide WHERE to put the test file by analyzing where existing tests live.
- **Action**:
    1. Identify the **Source Module** containing the class under test.
    2. Scan the entire project for test files (`*Test.java`, `*Spec.groovy`) and count them per module.
- **Decision Logic**:
    - **Scenario 1: Co-located (Same Module)**: 
        - If the **Source Module** already contains tests (or if the project has no tests yet).
        - **Strategy**: `Co-located`
        - **Test Source Root**: `[Source Module Path]/src/test/groovy` (or `java`)
    - **Scenario 2: Separate Test Module**: 
        - If a **different module** (e.g., `app-test`, `*-starter`, `*-api`) contains the majority of tests.
        - **Strategy**: `Separate Module`
        - **Target Test Module**: The module with the most tests.
        - **Test Source Root**: `[Target Test Module Path]/src/test/groovy` (or `java`)

#### Step B: Hunt for Base Test Classes or Annotations
- **Goal**: Find the existing Base Test Class or Annotation in the identified **Test Source Root**.
- **Search Strategy**:
    - Search for `@SpringBootTest`, `Specification`.
    - Look for class/annotation names like: `*BaseTest`, `*BaseSpec`, `*SpockTest`, `*IntegrationTest`.
    - **Crucial**: Some projects use a custom annotation (e.g., `@MyProjectTest`) instead of a base class inheritance. Check for annotations that meta-annotate `@SpringBootTest`.
    - Note the **Full Class Name** or **Annotation Name**.

#### Step C: Locate Database Assets
- **Action**: Search for `schema.sql` and existing data scripts to find the **Data Script Directory**.

#### Step D: Identify Project Boundaries (CRITICAL)
- **Goal**: Define the mocking strategy by identifying Internal vs. External dependencies.
- **Action**: Scan the project structure and package naming conventions.
- **Identify External Boundaries (Must Mock)**:
    - Look for packages/classes suggesting remote calls: `client`, `rpc`, `feign`, `sdk`, `remote`.
    - Look for middleware components: `mq`, `producer`, `sender`.
- **Identify Internal Boundaries (Must Autowire)**:
    - Look for core business packages: `service`, `manager`, `business`, `domain`.
    - Look for data access: `dao`, `mapper`, `repository`.
    - Look for utilities: `helper`, `util`.

#### Step E: Generate & Confirm (CRITICAL)
1. Read template: [`@/assets/test-guide-template.md`](../assets/test-guide-template.md)
2. Fill in the detected values.
3. Save as `test-guide.md`.
4. **STOP and ASK**:
   - "I have generated a `test-guide.md`. It seems your tests are located in `[Module Name]`. Please confirm the **Test Source Root** and **Base Test Class/Annotation** are correct."

### 3. If `test-guide.md` Exists (Read Mode)
- **Action**: Read the file immediately.
- **Constraint**: You MUST use the paths and classes defined in this file.