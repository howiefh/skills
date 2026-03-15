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

- **Success**: Command output contains "Test Passed" at the end.
  - **Evidence Before Claims (MANDATORY)**:
    1. **Verify Correctness**: Check that assertions are meaningful and deterministic.
    2. **Report**:
       > "Test generation complete:
       > - Result: N tests, 0 failures
       > - Verification: test correctly asserts expected behavior"

- **Failure**: Command output does NOT contain "Test Passed", OR contains error messages.
  - Read the report: `[MavenSubModule]/target/surefire-reports/[ClassName].txt` and `[MavenSubModule]/target/surefire-reports/TEST-[ClassName].xml`.
  - **Root Cause Investigation**
    - Read the test failure message completely
    - Identify: Is this a test issue or implementation issue?
    - Check: Stack trace, expected vs actual
  - **Phase 2: Pattern Analysis**
    - Find similar passing tests in the codebase
    - Compare: What's different between passing and failing?
    - Check: `test-guide.md` for correct setup

## 4. Refine & Fix

Based on the analysis, execute the fix

- **Hypothesis**
  - Form hypothesis: "I think X causes failure because Y"
  - Test hypothesis with minimal change
- **Fix**
  - Fix root cause, not symptom
  - Re-run tests to verify
- **Scenarios**:
  - **Scenario A: Test Code Error** (Syntax, wrong mocks, wrong assertion values), **Action**: Modify **TEST CODE**.
  - **Scenario B: Business Logic Error** (Test is correct, code behaves wrongly), **Action**: Modify **SOURCE CODE** (only if confident).
  - **Scenario C: Environment/Config Error** (Missing H2 table, Data init fail, Context load fail), **Action**: Fix `schema.sql`, `data.sql`, or Spring config.

**DO NOT:**
- Randomly change code hoping something works.
- Skip tests to "speed up".
- Increase timeouts instead of finding root cause.

## 5. Loop Limit

Retry up to **3 times**. If it still fails:
- STOP.
- Question: Is the test correct? Is the implementation correct?
- Escalate to user if architectural issue.

