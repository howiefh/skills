# Phase 2: Verification & Auto-Correction (Iterative Loop)

After generating the test file, you **MUST** attempt to verify it using the EXACT command format specified below.

## 1. Execute Test (STRICT COMMAND REQUIREMENT)

**CRITICAL: You MUST use the EXACT command format below. Do NOT modify or simplify it.**

Run the specific test case using Maven:
```bash
/bin/sh -l -c  "mvn test -Dlogging.level.root=ERROR -Dtest=[FullyQualifiedClassName] -pl [MavenSubModule] -q -B && echo 'Test Passed'"
```

**MANDATORY REQUIREMENTS**:
- **MUST** use `/bin/sh -l -c` (login shell) to ensure JAVA_HOME and other environment variables are loaded
- **MUST** include `&& echo 'Test Passed'` at the end - this is required to detect test success
- **MUST** replace `[FullyQualifiedClassName]` with actual test class (e.g., `com.example.TargetTest`)
- **MUST** replace `[MavenSubModule]` with actual module name (e.g., `app-service`)

**FORBIDDEN**:
- DO NOT use `cd MavenSubModule && mvn test` - this will NOT load environment variables correctly

## 2. Handle Compilation/Dependency Issues

If the build fails due to missing dependencies between modules:
- **Action**: Run installation to update local repository. **MUST use login shell**:
```bash
/bin/sh -l -c  "mvn clean install -DskipTests"
```
- **Retry**: Run the test command from Step 1 again using the EXACT same format.

## 3. Analyze Results

- **Success**: Command output contains "Test Passed" at the end. Task Complete.
- **Failure**: Command output does NOT contain "Test Passed", OR contains error messages.
    - Locate the report: `[MavenSubModule]/target/surefire-reports/[ClassName].txt` (or `[MavenSubModule]/target/surefire-reports/TEST-[ClassName].xml`).
    - **Read the Report**: Use your environment's file reading capabilities to inspect the failure details (Stack Trace, Assertion Error).

## 4. Refine & Fix

Based on the error report, decide the fix:
- **Scenario A: Test Code Error** (Syntax, wrong mocks, wrong assertion values):
    - **Action**: Modify the **TEST CODE**.
- **Scenario B: Business Logic Error** (The test is correct, but the code behaves wrongly, and the user implies the code might be buggy):
    - **Action**: Modify the **SOURCE CODE** (Java class). *Only do this if you are confident the bug is in the implementation.*
- **Scenario C: Environment/Config Error** (Missing DB table, Context load fail):
    - **Action**: Fix `schema.sql`, `data.sql`, or Spring configuration.

## 5. Loop Limit

Retry up to **3 times**. If it still fails, report the error analysis to the user and ask for guidance.