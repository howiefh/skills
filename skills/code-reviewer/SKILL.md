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
       2. Copy the template from [`assets/coding-guide-template.md`](assets/coding-guide-template.md) to `coding-guide.md` in the project root.
       3. **Explore the codebase**: Sample several representative source files to analyze existing patterns for naming conventions, file structure, and common library usage.
       4. **Update the draft**: Fill in the `[TODO]` sections of the newly created `coding-guide.md` with your findings.
       5. **Present for confirmation**: Show the auto-populated guide to the user and ask for approval before proceeding.
          > "I've drafted the following `coding-guide.md` based on your project. Does this look correct? Please confirm or provide corrections."
          > (Display the content of the generated `coding-guide.md`)

c. **Get Code Changes**: Use `git` commands directly to get the code diff based on the determined scope.
   - To review staged changes: `git diff --staged`
   - To review all changes: `git diff HEAD`

### 2. Perform In-Depth Analysis

Analyze the collected code diff. For each change, evaluate it against the following **Review Pillars**, synthesizing public knowledge (language best practices, e.g., Python's PEP 8, Java's google style guide, JavaScript's idioms) with private knowledge (project rulebooks):

1.  **Requirements Adherence (from `openspec/`)**
2.  **Project Standards Adherence (from `coding-guide.md`)**
3.  **Language Best Practices & Idioms**
4.  **Maintainability, Readability, and Security**

### 3. Present Prioritized Review Report

Consolidate all findings into a structured, prioritized report. **The format is mandatory.**

Refer to [`references/report_examples.md`](references/report_examples.md) for detailed examples of how to structure each finding for different languages. The general structure is:

- A top-level summary.
- Sections for `🔴 Critical`, `🟡 Improvement`, and `🟢 Nitpick`.
- Each finding includes **Location**, **Reason**, and a **Proposed Change** as a diff.

After presenting the full report, ask for confirmation:
> "Awaiting your confirmation to apply fixes. You can say 'apply all', 'apply C1, I1' (for Critical 1, Improvement 1), or 'skip all'."

### 4. Apply Approved Fixes

This is a **low-freedom, deterministic** step.

a. **Await Confirmation**: Do not proceed until the user explicitly approves which suggestions to apply.

b. **Apply Changes Reliably**: For each approved suggestion, perform the change by generating and applying a patch.

c. **Report Completion**: After applying all approved patches, confirm completion and show the final result.

> "I have successfully applied the approved changes. Here is the final state of your code:"
>
> **(Summary the final `git diff` to the user for verification.)**
