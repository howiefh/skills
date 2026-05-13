# Single Change Fast-Forward Procedure

This document outlines the detailed sub-workflow for creating all necessary artifacts for a single OpenSpec change proposal.

## Steps

### Step 1. Derive Name and Create Directory

From the change unit's comprehensive description, derive a `kebab-case` name. Then, create the change directory:
```bash
openspec new change "<kebab-case-name>"
```

### Step 2. Initiate Iterative Artifact Generation Loop

This is a loop driven by the `openspec status` command. You will repeat these steps until the change is ready for implementation.

1. **Check Status**: Run `openspec status` to get the current state.
   ```bash
   openspec status --change "<kebab-case-name>" --json
   ```
   Parse the JSON to get:
   - `applyRequires`: array of artifact IDs needed before implementation (e.g., `["tasks"]`)
   - `artifacts`: list of all artifacts with their status and dependencies

2. **Identify Ready Artifact**: Find an artifact in the `artifacts` array with `status: "ready"`. This is the next artifact to create.

3. **Generate the Ready Artifact**:

   a. **Get Instructions**: Get the build instructions for the ready artifact.
   ```bash
   openspec instructions <artifact-id> --change "<kebab-case-name>" --json
   ```

   b.  **Read Dependencies**: If the artifact has `dependencies`, read the content of those completed files for context.

   c. **Synthesize and Generate Content**: Follow this procedure precisely:
     - **Start with the Structure**: Use the `template` field from the instructions JSON as the skeleton.
     - **Understand Constraints**: Review the `context` and `rules` fields. These are **constraints for you, not content for the file**. Do not copy them.
     - **Gather Information**: Use the **comprehensive description** for this change unit and the content of any **dependency artifacts**.
     - **Fill the Template**: Populate the template by synthesizing your information while adhering to all instructions and constraints.
     - **Specifics for `design.md`**: It MUST include concrete details that can guide development work, such as table creation statements, pseudocode for workflows, and key technical decisions. To prevent `design.md` from becoming too large, table creation statements and pseudocode can reference external files within the change directory.

   d.  **Write the File**: Write the final content to the `outputPath`.

4. **Repeat**: Go back to step `1.` (`Check Status`). Continue this loop until a final status check shows that all artifacts in `applyRequires` have a status of `"done"`.

### Step 3. Report Completion

Once the generation loop is complete, report success to the user.
> ✓ Fast-forward creation complete for: `<kebab-case-name>`

## Artifact Creation Guidelines

- Follow the `instruction` field from `openspec instructions` for each artifact type
   - You MUST use the `openspec instructions <artifact-id> --change "<kebab-case-name>" --json` command to generate each artifact. 
   - DO NOT use your own structure, or it will cause downstream tools to fail, leading to 10x more rework.
- The schema defines what each artifact should contain - follow it
- Read dependency artifacts for context before creating new ones
- Use `template` as the structure for your output file - fill in its sections
- **IMPORTANT**: `context` and `rules` are constraints for YOU, not content for the file
   - DO NOT copy `<context>`, `<rules>`, `<project_context>` blocks into the artifact
   - These guide what you write, but should never appear in the output
