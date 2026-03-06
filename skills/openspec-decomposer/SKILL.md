---
name: openspec-decomposer
description: Generates multiple OpenSpec change proposals from technical and test case documentation. Use when a large technical plan needs to be broken down into executable changes for an AI coding tool.
---

# OpenSpec Decomposer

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

This is the core analysis step. Create a list of self-contained "change descriptions" that will serve as the input for the generation step.

a. **Parse Documents**
- Read the technical specification and test case documents.

b. **Define Change Units and Formulate Descriptions**
- Divide the overall work into logically independent change units.
- For each unit, create a **single, comprehensive description** that encapsulates its goal, combining the high-level goal, key implementation details, and acceptance criteria.
> **Example**: *"This change is to add user authentication. It involves creating `/login` and `/logout` endpoints. Credentials must be verified against the user database. A successful login should return a JWT; a failed login must return a 401."*

c. **Confirm the Plan with the User**
- Present the list of change units and ask for approval before proceeding.
> "I have analyzed the documents and plan to create [N] changes... Should I proceed?"

### 3. Execute Generation for Each Change (Loop)

Loop through each confirmed change unit from the plan. For each unit, you must generate a complete OpenSpec proposal.

**To do this, you will now read and strictly follow the detailed, step-by-step procedure outlined in the reference document: [`references/single_change_fast_forward_procedure.md`](references/single_change_fast_forward_procedure.md)**.

After completing the procedure for one change, report its completion and move to the next change unit in the loop.

### 4. Final Output

After the loop finishes, provide a final summary to the user.
> "All change proposals have been created! You can find them in the `openspec/changes/` directory..."
>
> To start implementation, pick a change and run `/opsx:apply`, or ask me to implement the first task." 
