---
name: code-reviewer
description: Performs an expert-level review of local git changes. It intelligently detects the review scope, analyzes code against project rules (openspec/, coding-guide.md) and language best practices, presents a prioritized report, and automatically applies approved fixes. It can also initialize a coding guide from a template.
---

# Code Reviewer

This skill orchestrates a professional, automated code review loop for local git changes. It acts as an expert peer, combining its deep knowledge of programming best practices with your project's specific rules to provide clear, actionable feedback.

## Workflow

Strictly follow these four steps.

### 1. Identify Scope and Prepare Environment

First, intelligently establish the context for the review.

a. **Determine Review Scope**:
   - **First, check the conversation context**: If the user has already specified a scope (e.g., "review my staged files"), use it.
   - **Otherwise, default to all changes**: Assume the scope is all uncommitted changes (staged and unstaged) and inform the user.
     > "I will review all your uncommitted changes (staged and unstaged)."

b. **Prepare Rulebooks**:
   - **Openspec**:
     - **First, check the conversation context**: If the user has already provided a path to an openspec change name, use that as the primary requirement source.
     - **Otherwise, use tools to discover it**:
       1. Run `openspec list --json` to get a list of available feature specifications.
       2. Run `git diff --name-only HEAD` to get a list of changed files.
       3. **Correlate the findings**: Analyze both lists to infer which spec(s) are most relevant to the changed files.
       4. **Act on your inference**:
           - If you find one clear match, state your assumption and proceed.
           - If you cannot determine a clear match, **present the options and ask the user to clarify**: `"Your changes seem to touch on multiple features. Which of these is the primary focus for this review: [List of options]?"`

   - **Coding Guide**: Check if `coding-guide.md` exists in the project root.
     - **If it exists**, read it.
     - **If it does not exist**:
       1. Inform the user: `"I noticed you don't have a 'coding-guide.md'. I will create a draft for you by analyzing your project's existing code."`
       2. Copy the template from [`assets/coding_guide_template.md`](assets/coding_guide_template.md) to `coding-guide.md` in the project root.
       3. **Explore the codebase**: Sample several representative source files to analyze existing patterns for naming conventions, file structure, and common library usage.
       4. **Update the draft**: Fill in the `[TODO]` sections of the newly created `coding-guide.md` with your findings.
       5. **Present for confirmation**: Show the auto-populated guide to the user and ask for approval before proceeding.
          > "I've drafted the following `coding-guide.md` based on your project. Does this look correct? Please confirm or provide corrections."
          > (Display the content of the generated `coding-guide.md`)

c. **Get Code Changes**: Use `git` commands directly to get the code diff based on the determined scope.
   - To review staged changes: `git diff --staged`
   - To review all changes: `git diff HEAD`
   - To Review two commits: `git diff {BASE_COMMIT}..{REVIEW_COMMIT}`

### 2. Perform In-Depth Analysis

Analyze the collected code diff in two stages.

#### Stage 1: Requirements Adherence (Verification)

**First, load the full requirement context:**
1.  Run `openspec instructions apply --change "<change-name>" --json` to get the change directory and context files.
2.  Read all available artifacts (`tasks.md`, `specs/`, `design.md`) from the returned `contextFiles`.

**Then, verify the code against these artifacts across three dimensions:**

1.  **Completeness**:
    -   **Task Check**: Verify all tasks in `tasks.md` are marked complete (`- [x]`). Flag incomplete tasks as **CRITICAL**.
    -   **Spec Coverage**: Ensure every requirement in `specs/` has a corresponding implementation. Flag missing implementations as **CRITICAL**.

2.  **Correctness**:
    -   **Implementation Mapping**: Verify the logic accurately reflects the requirement's intent. Flag divergences as **WARNING**.
    -   **Scenario Coverage**: Verify all defined scenarios are handled in code or tests. Flag missing scenarios as **WARNING**.

3.  **Coherence**:
    -   **Design Adherence**: Verify code follows decisions in `design.md` (if present). Flag contradictions as **WARNING**.
    -   **Pattern Consistency**: Check for adherence to project patterns (naming, structure). Flag deviations as **SUGGESTION**.

*Note: If artifacts (specs/design) are missing, gracefully degrade by verifying what is available and noting skipped checks.*

#### Stage 2: Code Quality Review

Analyze the code for general quality issues:

1. **Project Coding Guide Adherence** (from `coding-guide.md`)
2. **Clean Code**: Meaningful names, single responsibility principle, DRY principle, graceful error handling, and follow the language’s coding style.
3. **Architecture**: Scalability, performance, security, and maintainability.
4. **Testing**: The functionality is covered by passing tests for the happy path and edge cases.

**IMPORTANT: Complete Stage 1 (Requirements) BEFORE Stage 2 (Quality).**

### 3. Present Prioritized Review Report

Consolidate all findings into a structured, prioritized report. **The format is mandatory.**

Refer to [`references/report_examples.md`](references/report_examples.md) for detailed examples of how to structure each finding for different languages. The general structure is:

**Part 1: Verification Summary**

Start with a summary of the Requirements Adherence:

```markdown
| Dimension    | Status                 |
|--------------|------------------------|
| Completeness | X/Y tasks, N reqs      |
| Correctness  | M/N reqs covered       |
| Coherence    | M followed/ N issues   |
| Clean Code   | N issues               |
| Architecture | N issues               |
| Testing      | M tests, N not covered |
```

**Part 2: Detailed Findings**

Group all issues (from Stage 1 and Stage 2) by priority:

- 🔴 Critical (Must fix): Incomplete tasks, missing requirements, security holes.
- 🟡 Improvement (Should fix): Spec divergences, missing scenarios, design contradictions.
- 🟢 Nitpick (Nice to fix): Pattern inconsistencies, minor style issues.

Each finding must include **Location**, **Reason**, and a **Proposed Change** as a diff.

After presenting the full report, ask for confirmation:
> "Awaiting your confirmation to apply fixes. You can say 'apply all', 'apply C1, I1' (for Critical 1, Improvement 1), or 'skip all'."

### 4. Apply Approved Fixes

This is a **low-freedom, deterministic** step.

a. **Await Confirmation**: Do not proceed until the user explicitly approves which suggestions to apply.

b. **Apply Changes Reliably**: For each approved suggestion, perform the change

c. **Verify After Each Fix**:
- Run: `mvn compile` or equivalent to verify no build errors
- If build fails: STOP, fix the build error, re-verify

d. **Report Completion**: After applying all approved patches, confirm completion and show the final result.

> "I have successfully applied the approved changes. Here is the final state of your code:"
>
> **(Summary the final `git diff` to the user for verification.)**

## Guardrails

**NEVER:**

- Skip Stage 1 (Requirements Adherence) - always verify requirements first
- Skip security review (even for "simple" changes)
- Skip concurrency review (even for "basic" features)
- Approve code with critical issues
- Skip any of the 4 review pillars
- Proceed without user confirmation before applying fixes
- Make changes without verification after fixing

**If you catch yourself doing any of these: STOP and complete properly.**

**NO EXCUSE:**

| Excuse | Reality |
|--------|---------|
| "Code looks fine, no deep check needed" | Subtle bugs live in details |
| "It's just an improvement, not critical" | Improvements prevent tech debt |
| "Code runs, security doesn't matter" | Security bugs = data breaches |
| "User said skip review" | Review protects the user |
| "Skip security check for speed" | Security bugs are the most expensive |
| "Skip concurrency checks" | Race conditions are hard to debug later |
| "This is just nitpick" | Nitpicks accumulate into bad code |

**If you catch yourself thinking any of these: STOP and complete full review.**

