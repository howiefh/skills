---
name: test-spec-writer
description: Generate standardized, comprehensive test cases from requirements or technical documents. Produces a machine-readable test case file for mind map visualization and a human-readable test report. Handles New/Modify/Remove scenarios with strict "Given/When/Then" formatting and coverage analysis.
---

# Test Spec Writer

This skill generates comprehensive, standardized test cases based on requirement documents or technical specifications. It enforces a strict, machine-readable format for test cases while providing a separate, human-readable report for context and coverage analysis.

## Core Principles

1.  **Comprehensive Coverage**: Every requirement must have test cases covering:
    *   **Functional (Happy Path)**: Normal use cases and core functionality.
    *   **Edge Cases**: Boundary values, empty inputs, maximum limits, and unusual but valid inputs.
    *   **Error Handling**: Invalid inputs, system failures (e.g., network errors), and permission issues.
    *   **State Transitions**: If the feature is stateful, all valid and invalid state changes must be tested.
2.  **Standardization & Classification**: Strictly classify requirements as `新增需求` (New), `修改需求` (Modify), or `移除需求` (Remove) to structure the tests logically.
3.  **Strict Format**: Use `Given/When/Then` (Gherkin-style) for all scenarios.
4.  **Traceability**: Maintain a clear, verifiable link between each requirement and its corresponding test cases.
5.  **Clarity & Actionability**: Test steps must be unambiguous and executable by a QA engineer without needing to re-read the original requirements.

## Workflow

### Step 1: Gather Full Context

1.  **Gather Inputs**: Read the provided requirement document (e.g., PRD file) or capture the user's verbal description of the new/changed feature.

2.  **Analyze Existing Context (CRITICAL for Modifications)**: Before designing any tests, understand the current state.
    *   **Search for Specifications**: Look for existing specifications in `openspec/specs/` or other documentation directories to understand the intended behavior.
    *   **Search Codebase**: Use the search codebase tool to understand the current implementation. This is essential for identifying potential regression impacts.
    *   **CRITICAL**: Do not assume behavior; verify against existing code or specs. This step provides the baseline for regression testing.

    **For modification requirements, use root-cause tracing:**
   
    a. **Find the affected code**: Search for the function/class being modified
    b. **Trace the call chain**: What calls this? What does this call?
    c. **Identify side effects**: What other functions share state with this?
    d. **List regression risks**: What could break due to this change?
   
    Example:
    - Change: Add validation to login API
    - Regression risks: Forgot password flow, OAuth integrations, session management
   
    **Document these regression risks** - they become your regression test cases.

3.  **Identify Gaps and Clarify**: After gathering both new requirements and existing context, analyze for ambiguities or conflicts. Ask User Question to clarify.
    *   "What are the acceptance criteria for this feature?"
    *   "Are there any specific boundary values to consider (e.g., max/min number of items)?"
    *   "How should the system behave on invalid input or when a user lacks permission?"
    *   "Can you describe the different states this feature can be in (e.g., 'draft', 'published', 'archived')?"
    *   "I see the current implementation does X. The new requirement is Y. Is this change intended to replace X completely, or should both behaviors coexist?"

### Step 2: Classify Changes and Design Scenarios

1.  **Classify Requirements**: Categorize each requirement into `新增需求`, `修改需求`, or `移除需求`.
2.  **Design Scenarios**: Based on the full context gathered in Step 1, design test scenarios for each requirement across all four coverage categories (Functional, Edge, Error, State).
    *   For `修改需求`, explicitly include **regression scenarios** to verify that changes do not break existing, unrelated functionality.
    *   For `移除需求`, focus on verifying the feature is gone and that any specified `原因` (Reason), and `迁移方案` (Migration Path) works.

### Step 3: Structure and Generate Test Case Content

1.  **Assign Unique IDs**: Generate a unique ID for each test case using the convention `TC-<Type>-<Number>` (e.g., `TC-F-001`, `TC-E-001`). Prefixes are `F` (Functional), `E` (Edge), `ERR` (Error), `ST` (State).
2.  **Prepare Content for Two Files**: The output is split to ensure one file remains strictly compatible with `xmindmark`.
    *   **File 1 (Test Cases for `xmindmark`)**: Contains only the hierarchical test case data.
    *   **File 2 (Test Report)**: Contains metadata, the coverage matrix, and notes.

### Step 4: Validate with Quality Checklist

Before writing the files, perform a final internal check:
- [ ] Does every requirement have at least one test case?
- [ ] Are happy paths for all primary user flows covered?
- [ ] Are boundary values, empty inputs, and max limits tested (Edge Cases)?
- [ ] Are invalid inputs and system failure scenarios covered (Error Handling)?
- [ ] Are all state transitions tested (if applicable)?
- [ ] **For modification tasks:** Are regression scenarios included?
- [ ] **For modification tasks:** Have you traced the call chain to find all affected code?
- [ ] Are all Test Case IDs unique and follow the `TC-<Type>-<Number>` convention?
- [ ] Is the `Test Coverage Matrix` correctly filled out?
- [ ] **Given/When/Then format is strictly followed**

### Step 5: Generate and Write Output Files

1.  **Define Output Location**: Write all files to the `docs/test-cases/` directory. The `<name>` is derived from the feature name.
2.  **Write Test Case File**: Create `docs/test-cases/<name>/test-cases.md` using the strict template.
3.  **Write Test Case Report File**: Create `docs/test-cases/<name>/test-cases-report.md` with supporting information.

---

#### File Templates (Strict Adherence)

##### `docs/test-cases/<name>/test-cases.md` (for xmindmark)

```markdown
需求名称 <!-- One and only one requirement title at the first line -->

- 新增需求: <!-- Feature Name -->
  - 场景: [Test Case Title] (TC-F-001)
    - **当** <!-- Action/Condition -->
    - **则** <!-- Expected Result -->
  - 场景: [Test Case Title] (TC-E-001)
    - **当** <!-- Action/Condition -->
    - **则** <!-- Expected Result -->

- 修改需求: <!-- Feature Name -->
  - 场景: [Test Case Title] (TC-F-002)
    - **当** <!-- Action/Condition -->
    - **则** <!-- Expected Result -->

- 移除需求: <!-- Feature being removed -->
  - **原因**: <!-- Reason for removal -->
  - **迁移方案**: <!-- Migration path or alternative -->
```

##### `docs/test-cases/<name>/test-cases-report.md` (for human review)

```markdown
# 测试用例: [Requirement Title]

## Overview

- **需求地址**: [PRD file path or user description]
- **测试用例覆盖总结**: [This report validates functional flows, boundary conditions, error handling, and state transitions for the specified feature.]

## 测试覆盖矩阵

| 需求 ID | 需求描述 | 关联测试用例 ID | 覆盖状态 | 说明 |
| :--- | :--- | :--- | :--- | :--- |
| REQ-001 (Regression) | 用户登陆 | TC-F-001 | ✓ Complete | 验证现有的登录逻辑未受影响 |
| REQ-002 | 导出用户数据 | TC-F-002, TC-E-001, TC-ERR-001 | ✓ Complete | 覆盖成功流程、无效输入和边界检查 |

## 备注与假设
- 性能测试未包含在本文档中，将单独处理。
- 除非测试用例的前提条件中另有说明，否则默认用户已通过身份验证。
```

---

### Step 6: Visualize

1. **Execute Directly**: Attempt to generate the mindmap first:

```bash
xmindmark --outputDir ./docs/test-cases/<name> docs/test-cases/<name>/test-cases.md
```
No output from the command signifies a successful execution.

2. **Error Handling**: If the command fails (e.g., command not found), run the following combined command:

```bash
npm install xmindmark -g && xmindmark --outputDir ./docs/test-cases/<name> docs/test-cases/<name>/test-cases.md
```

### Step 7: Verify Before Reporting (MANDATORY)

Before reporting completion, verify:

1. **File Existence Check**:
   - Ensure `docs/test-cases/<name>/test-cases.md` strictly follows the template.
   - Ensure `docs/test-cases/<name>/test-cases-report.md` strictly follows the template.

2. **xmindmark Verification**:
   - If xmindmark succeeded (no output = success)
   - Verify mind map files were generated

3. **Evidence-Based Reporting**:
   > "Test spec generation complete:
   > - Test cases file: created at <path>
   > - Test report file: created at <path>
   > - xmindmark: <success/failed>
   > - Verification: all files verified"

## Guardrails

**NEVER:**

- Skip Step 1 (Gather Full Context) - this is MANDATORY
- Write test cases without understanding current implementation
- Copy existing test cases without analyzing regression impact
- Assume requirements are complete without clarification
- Skip edge cases "because they're unlikely"
- Skip error handling scenarios "because errors are rare"

**If you catch yourself doing any of these: STOP and restart the step.**

**CRITICAL: Step 1 is mandatory. Violating this will produce incorrect test cases.**

**NO EXCUSE:**

| Excuse | Reality |
|--------|---------|
| "Feature is simple, no test cases needed" | Every feature needs test coverage |
| "Existing code is already tested" | New requirements may change behavior |
| "User will provide test cases" | AI should generate comprehensive cases |
| "I understand the requirements, no need to verify code" | Understanding ≠ correct implementation |
| "Skip Step 1 to save time" | Missing context = wrong test cases = 10x rework |
| "I can use my own format to write test cases" | Not following template = wrong xmind = 10x rework. |

**If you catch yourself thinking any of these: STOP and complete Step 1 first.**
