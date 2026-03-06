---
name: spec-coder
description: Implements an OpenSpec change by orchestrating code generation, code review, and test generation. It uses a quality-first workflow (code -> review -> test) to ensure standards are met before testing. It gracefully handles missing dependencies.
---

# Spec Coder

This skill automates the implementation of an OpenSpec change by intelligently orchestrating a sequence of specialized skills: `code-generator`, `code-reviewer`, and `spock-test`. It ensures a high-quality, end-to-end delivery process.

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

a. **Check for Required Skills**:
- **Discover the list of all available skills** by using your built-in tools, falling back to running `npx skills ls -g`, then reading `.agent/AGENTS.md`, and ultimately running `openskills list`.
- **From that list, verify** if `code-generator`, `code-reviewer`, and `spock-test` are present. Mark any missing skill as **unavailable**.

b. **Analyze Tasks**:
- Run `openspec instructions apply --change "<change-name>" --json` to get the context and tasks.
- Read the list of pending tasks and classify them into two groups: `Implementation Tasks` and `Test Tasks`.

### 3. Formulate Plan and Confirm with User

Based on the capability assessment, create a clear, actionable plan reflecting the new **quality-first workflow** and get user approval.

a. **Build the Plan**: Create a to-do list with the correct sequence.
1.  Map each `Implementation Task` to the `code-generator` skill.
2.  Add a **Code Review** step immediately after all implementation tasks.
3.  Map each `Test Task` to the `spock-test` skill.

b. **Present the Plan with Notices**:
- **CRITICAL**: Before showing the to-do list, explicitly state which skills are missing and the consequences.
- **Example Plan (All Skills Available)**:
  > "All required skills are available. To implement `<change-name>`, I will follow this 'Quality-First' workflow:
  >
  > 1.  Use `code-generator` to create the implementation for "Create User Facade".
  > 2.  **Use `code-reviewer` to analyze the new code for quality and standards compliance.**
  > 3.  Use `spock-test` skill to write tests for "Test User Facade".
  >
  > Should I proceed?"

- **Example Plan (Graceful Degradation - `code-reviewer` missing)**:
  > "**Notice**: The `code-reviewer` skill was not found. I will proceed with code and test generation, but **cannot guarantee the code quality.**
  >
  > To implement `<change-name>`, I will:
  > 1.  Use `code-generator` to generate code for "Create User Facade".
  > 2.  **SKIP** the code review step.
  > 3.  Use `spock-test` to write tests for the un-reviewed code.
  >
  > Do you want to continue without this quality check?"
- **Do not proceed without user confirmation.**

### 4. Generation and Execution (Loop)

After the plan is confirmed, execute the planned steps in the correct sequence.

a. **For Implementation Tasks**:
- **You must read and follow the procedure in  [`references/synthesis_guide.md`](references/synthesis_guide.md)**.
- Report progress: `✓ Generated implementation file: <path/to/file.java>`.

b. **For the Code Review Step**:
- **If `code-reviewer` is available**:
  1.  Invoke the `code-reviewer` skill. The scope is all new/changed files.
  2.  Present the review report to the user.
  3.  Ask for confirmation to apply fixes: "The `code-reviewer` found issues. Should I apply the suggested fixes before testing?"
  4.  If confirmed, instruct the `code-reviewer` to apply all approved fixes.
  5.  Report progress: `✓ Code review complete. <N> fixes applied.`

c. **For Test Tasks**:
- **If `spock-test` is available**:
  - Invoke the `spock-test` skill, providing it with the specs, design, and the **reviewed and potentially modified** implementation code.
  - Report progress: `✓ Generated test file via spock-test: <path/to/Test.groovy>`.

### 5. Finalization and Verification

Once all *planned* tasks are complete, finalize the change.

a. **Mark Tasks as Complete**:
- Open the `tasks.md` file.
- For every task that was successfully executed, change its status from `- [ ]` to `- [x]`.

b. **Verify and Report**:
- Run `openspec status --change "<change-name>"`.
- Present a final summary that clearly distinguishes between completed and skipped tasks.
  > "**Implementation of `<change-name>` is complete!**
  >
  > **Completed:**
  > - [x] Create User Facade (Code Generated)
  > - [x] Code Quality Review (Passed with fixes)
  > - [x] Test User Facade (Tests Generated)
  >
  > **Skipped (missing skill):**
  > - [ ] *(e.g., Any tasks that were skipped due to missing skills)*
  >
  > You can now commit the changes."
