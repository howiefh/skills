---
name: spec-splitter
description: Generates multiple OpenSpec change proposals from technical and test case documentation. Use when a large technical plan needs to be broken down into executable changes for an AI coding tool.
---

# Spec Splitter

This skill orchestrates the decomposition of large technical documents into multiple, independent OpenSpec change proposals. Its primary function is to analyze and partition the work, then to delegate the generation of each proposal to a detailed fast-forward procedure.

## Workflow

Strictly follow the four high-level steps below.

### 1. Collect Information (Input)

This skill requires one or more documents to define the scope of work.

a. **Get Technical Document Path**
Ask the user for the path to the technical specification document.
> "Please provide the path to the technical specification document (e.g., `docs/tech_spec.md`)."

b. **Get Test Case Document Path (Optional but Recommended)**
Ask the user for the path to the test case document.
> "(Optional, but highly recommended) Please provide the path to the associated test case document (e.g., `docs/test_cases.md`)."

### 2. Analyze and Formulate Change Units

This is the core analysis step. You must analyze the document's complexity and divide the work into self-contained "change descriptions".

a. **Parse Documents**
- Read the technical specification and test case documents.

b. **Scope Check (MANDATORY)**

Before defining change units, evaluate the scope:

**If the technical document covers multiple independent subsystems:**
- Suggest breaking into separate technical specs first
- Each subsystem should produce working, testable software on its own
- Only proceed with splitting if all parts are truly independent

**Decision tree:**
```
Is the technical document complex (>10 major components)?
  → YES: Consider if splitting into sub-specs first
  → NO: Proceed to change unit analysis

Do all components depend on each other?
  → YES: Single OpenSpec change with multiple tasks
  → NO: Multiple independent OpenSpec changes
```

c. **Define Change Units and Formulate Descriptions**
- Divide the overall work into logically independent change units.
- For each unit, create a **single, comprehensive description** that encapsulates its goal, combining the high-level goal, key implementation details, and acceptance criteria.
> **Example**: *"This change is to add user authentication. It involves creating `/login` and `/logout` endpoints. Credentials must be verified against the user database. A successful login should return a JWT; a failed login must return a 401."*

d. **Confirm the Plan with the User**
- Present the list of change units and ask for approval before proceeding.
> "I have analyzed the documents and plan to create [N] changes... Should I proceed?"

### 3. Execute Generation for Each Change (Loop)

Loop through each confirmed change unit from the plan. For each unit, you must generate a complete OpenSpec proposal.

**To do this, you will now read and strictly follow the detailed, step-by-step procedure outlined in the reference document: [`references/single_change_fast_forward_procedure.md`](references/single_change_fast_forward_procedure.md)**.

After completing the procedure for one change, report its completion and move to the next change unit in the loop.

### 4. Final Output

After the loop finishes:

1. **Verify all change proposals**:
   Run `openspec status` to check the proposal's state:
   ```bash
   openspec status --change "<change-name>" --json
   ```
   Then, verify the following:
   - **All artifacts are `done`**: In the JSON output, confirm that the `status` for every artifact is `done`.
   - **Review `proposal.md` for Rationale and Scope**:
      - It must explain **Why** the change is needed and **What Changes** it does.
      - It should define the **Capabilities** and **Impact**.
   - **Examine `design.md` for Technical Details**:
      - It must include key implementation details like decisions, table designs or flowcharts.
   - **Inspect `spec.md` for Comprehensive Scenarios**:
      - It must include happy paths, boundary conditions, and error scenarios.
   - **Validate `tasks.md` for Coverage and Atomicity**:
      - Tasks must be independent and fully cover the requirements.

2. **Check for dependencies**:
   - Verify no circular dependencies between changes
   - Ensure dependent changes are ordered correctly

3. **Report with evidence**:
   > "Created <N> OpenSpec change proposals:
   > - <change-1>: <M> tasks
   > - <change-2>: <L> tasks
   >
   > To start implementation, pick a change and use `spec-coder` skill."

## Guardrails

**NEVER:**

- Skip Step 1 (Collect Information) - always read the documents first
- Guess change boundaries without analyzing dependencies
- Create a single "monolithic" change "for simplicity"
- Proceed without user confirmation on the change unit plan
- Generate proposals without following the reference procedure

**If you catch yourself doing any of these: STOP and restart the step.**

**NO EXCUSE:**

| Excuse | Reality                                                              |
|--------|----------------------------------------------------------------------|
| "Tech document is too complex to split" | Complex docs need MORE splitting, not less                           |
| "All features are interdependent" | Find the boundaries - most aren't truly coupled                      |
| "No test cases, can't split" | Test cases help but aren't required - requirements define boundaries |
| "One big change is easier" | Big changes = big risk = hard to review = slow to merge              |
| "I'll skip the analysis and guess" | Wrong boundaries = failed implementation = 10x rework                           |

**If you catch yourself thinking any of these: STOP and do proper analysis.**
