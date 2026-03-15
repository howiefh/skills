---
name: spec-coder
description: Implements an OpenSpec change by orchestrating code generation, test generation, and code review. It uses a quality-first workflow (code -> test -> review) to ensure standards are met. It gracefully handles missing dependencies.
---

# Spec Coder

This skill automates the implementation of an OpenSpec change by intelligently orchestrating a sequence of specialized skills: `code-generator`, `spock-test`, and `code-reviewer`. It ensures a high-quality, end-to-end delivery process.

## Workflow

This is a high-level orchestration workflow. Strictly follow these steps in order.

### 1. Identify Primary Target

First, identify the OpenSpec change to be implemented. This is a mandatory prerequisite.

- **Select the OpenSpec Change (Automated First)**:
  - **Priority 1 (Direct Input/Context)**: Use the change name if provided in the prompt or inferred from conversation.
  - **Priority 2 (Automatic Selection)**: Run `openspec list --json`. If only one active change exists, **automatically select it**.
  - **Final Fallback (User Choice)**: Only if multiple active changes exist and none were specified, ask the user to select one.
  - **Confirmation**: Announce the selected change: "Working on OpenSpec change: `<change-name>`". If no change can be identified, stop and inform the user.

### 2. Pre-flight Check & Capability Assessment

Before planning, verify that all necessary "expert" skills are available and analyze the tasks.

a. **Check for Required Tools & Skills**:
- **Check OpenSpec CLI**: Verify that `openspec` is installed with`openspec -V`.
- **Discover Skills**: Check available skills using built-in tools or `npx skills ls -g`.
- **Verify Key Skills**: Confirm if `code-generator`, `spock-test`, and `code-reviewer` are present. Mark any missing skill as **unavailable**.

b. **Analyze Tasks**:
- Run `openspec instructions apply --change "<change-name>" --json` to get the context and tasks.
- Read the list of pending tasks and classify them into two groups: `Implementation Tasks` and `Test Tasks`.

### 3. Formulate Plan and Confirm with User

Based on the capability assessment, create a clear, actionable plan reflecting the **quality-first workflow** and get user approval.

a. **Build the Plan**: Create a to-do list with the correct sequence.
1.  Map each `Implementation Task` to the `code-generator` skill.
2.  Map each `Test Task` to the `spock-test` skill.
3.  Add a **Code Review** (Requirements Adherence & Code Quality) step after tests.

b. **Present the Plan with Notices**:
- **CRITICAL**: Before showing the to-do list, explicitly state which skills are missing and the consequences.
- **Example Plan (All Skills Available)**:
  > "All required skills are available. To implement `<change-name>`, I will follow this 'Quality-First' workflow:
  >
  > 1.  Use `code-generator` to create the implementation for "Create User Facade".
  > 2.  Use `spock-test` skill to write tests for "Test User Facade".
  > 3.  **Use `code-reviewer` to analyze the new code for requirements adherence and quality.**
  >
  > Should I proceed?"
- **Do not proceed without user confirmation.**

### 4. Generation and Execution (Loop)

After the plan is confirmed, execute the planned steps in the correct sequence.

a. **For Implementation Tasks**:
- **You must read and follow the procedure in  [`references/synthesis_guide.md`](references/synthesis_guide.md)**.
- Report progress: `✓ Generated implementation file: <path/to/file.java>`.

b. **For Test Tasks**:
- **If `spock-test` is available**:
  - Invoke the `spock-test` skill, providing it with the specs, design, and the implementation code.
  - Report progress: `✓ Generated test file via spock-test: <path/to/Test.groovy>`.

c. **For Review Step**:
- **If `code-reviewer` is available**:
  1.  Invoke the `code-reviewer` skill. The scope is all new/changed files.
  2.  Present the review report to the user.
  3.  Ask for confirmation to apply fixes: "The `code-reviewer` found issues. Should I apply the suggested fixes?"
  4.  If confirmed, instruct the `code-reviewer` to apply all approved fixes.
  5.  Report progress: `✓ Code review complete. <N> fixes applied.`

### 5. Finalization and Verification

Once all *planned* tasks are complete, finalize the change.

a. **Mark Tasks as Complete**:
- Open the `tasks.md` file.
- For every task that was successfully executed, change its status from `- [ ]` to `- [x]`.

b. **Verify Before Reporting (MANDATORY)**:
- **Evidence before claims.**
- **Run full build**: `mvn clean compile` or equivalent (Must pass).
- **Run tests**: Execute generated tests (Must pass).
- **Verify git status**: Check changed files.

c. **Report Completion**:
- Run `openspec status --change "<change-name>"`.
- Present a final summary:
  > "**Implementation of `<change-name>` is complete!**
  >
  > **Evidence:**
  > - Build: PASS
  > - Tests: PASS
  > - Review: Completed
  >
  > **Completed Tasks:**
  > - [x] Implementation
  > - [x] Tests
  > - [x] Review
  >
  > You can now commit the changes."

---

## Guardrails

**NEVER:**

- Skip Pre-flight Check  - always verify capabilities first
- Start implementation without OpenSpec change context
- Skip test - tests are mandatory
- Skip Code Review - review is mandatory
- Proceed with "minor" code review issues unfixed
- Mark tasks complete in tasks.md before verifying they actually work

**If you catch yourself doing any of these: STOP and complete the step properly.**

**NO EXCUSE:**

| Excuse                                             | Reality |
|----------------------------------------------------|---------|
| "Task is simple, no test needed"                   | Every task needs tests - that's the workflow |
| "Minor code review issues, skip fixing"            | Minor issues become major issues |
| "I understand the requirements, no need to verify" | Understanding ≠ implementation match |
| "User didn't require full testing"                 | Test workflow is mandatory in this skill |
| "Skip code review, I know the requirements"        | You might miss something - review is mandatory |
| "Skip verification, code looks correct"            | Verification prevents bugs |

**If you catch yourself thinking any of these: STOP and complete all steps.**

**VIOLATION: Skipping review is a critical error. Reviews catch missed requirements and bugs.**