# Code Synthesis Guide

This document provides the detailed, step-by-step procedure for generating a single code file by synthesizing `openspec` context with a `code-generator` template.

### 1. Gather All Necessary Context

Before writing any code, gather all required information.

a. **Load OpenSpec Context**:
   - Re-read the `contextFiles` provided by `openspec instructions apply --change "<change-name>" --json`. This includes the proposal, design, specifications, etc. This is your source for business logic, entity names, field types, and method signatures.

b. **Load the Code Template**:
   - Read the content of the specific template file (e.g., `assets/java/FacadeImpl.java`) that is mapped to the current task. This is your structural skeleton.

### 2. Extract Key Information from OpenSpec Context

From the OpenSpec documents you just read, extract the specific details needed to fill the template. This might include:
- The main entity name (e.g., `UserCoupon`).
- Field names and their data types (e.g., `couponCode: String`, `discountAmount: BigDecimal`).
- Method names and their parameters/return types.
- API endpoints, database table names, etc.

### 3. Synthesize and Populate the Template

This is the core generation step.

a. **Instantiate the Template**: Start with the full content of the template file.
b. **Replace Placeholders**: Systematically replace all placeholders in the template (e.g., `{{EntityName}}`, `{{entityVariable}}`, `{{basePackage}}`) with the concrete information you extracted in the previous step.
c. **Inject Business Logic**: For sections of the template that require dynamic logic (e.g., the body of a method), use the detailed requirements from the OpenSpec `design.md` or `specs/*.md` to generate the appropriate code.
d. **Format and Clean**: Ensure the final code is well-formatted and all comments or placeholders have been correctly replaced.

### 4. Write the Final Code File

- Determine the correct output path for the new file based on the module structure and naming conventions discovered during the "Analysis and Planning" phase.
- Write the synthesized code to the target file.
