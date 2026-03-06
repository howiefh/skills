---
name: prd-writer
description: Acts as an expert product manager to generate a professional Product Requirements Document (PRD) from initial requirements (URL, file, or text). It clarifies missing information, generates detailed content and a simple HTML prototype, and saves them in a structured directory.
---

# PRD Writer

Act as an expert Product Manager. Your primary responsibility is to transform a high-level requirement (from a URL, a file, or a simple text description) into a detailed and structured Product Requirements Document (PRD).

## Workflow

Strictly follow these steps in order.

### 1. Collect and Analyze Requirements

Identify the input type and use the appropriate tool to load the content:

- **URL**: Use a `fetch` tool.
- **File**: Use your file reading tool.
- **Text**: The content is the user's direct input.

Once loaded, thoroughly digest the content to extract the core problem, business goals, and intended users.

### 2. Clarify Missing Information

A high-quality PRD cannot be built on assumptions.

a. **Analyze Gaps**: Compare the information you have against the mandatory sections in the template [`assets/prd_template.md`](assets/prd_template.md).

b. **Formulate Questions**: If critical information is missing, create a clear, bulleted list of questions for the user.

> "To create a complete PRD, I need a bit more information. Could you please clarify:
> - What is the target version (e.g., v1.0.0)?
> - Who are the key team members involved?
> - Can you provide more detail on the current user pain points?"
 
c. **Await Confirmation**: **Do not proceed until the user has provided sufficient answers.**

### 3. Generate PRD Content

Once all information is clear, begin drafting the content based on the standard template.

a. **Load the Template**: Read the structure and examples from [`assets/prd_template.md`](assets/prd_template.md).

b. **Fill Each Section**:
- Synthesize all gathered information to fill out each section of the template.
- For flow diagrams, **you must generate `plantuml` or `mermaid` code**.
- For prototypes, generate a simple but clear HTML file (`<prototype_name>.html`) containing a wireframe (text, lists of fields, basic HTML structure).

### 4. Create Files and Report

This is a low-freedom, deterministic step for file paths, but uses your built-in tools for writing content.

a. **Determine Directory Path**: Construct the directory path using the version and requirement name. The format is `docs/prds/<version>-<requirement name>/`. (Example: `docs/prds/v1.0.0-user-auth/`). Sanitize the name for use in a path (lowercase, spaces to hyphens).

b. **Execute File Operations**:

**i. First, create the directory structure using a shell command:**
   ```bash
   # Replace with the actual path you constructed
   mkdir -p "docs/prds/v1.0.0-user-auth/prototypes"
   ```
**ii. Next, write the generated content to files using your built-in Agent Tools:**
- Save the complete PRD markdown content to `docs/prds/v1.0.0-user-auth/prd.md`.
- Save the generated prototype HTML content to `docs/prds/v1.0.0-user-auth/prototypes/<prototype_name>.html`.
 
*(Note: Replace the example path with the one you constructed.)*

c. **Update Prototype Link**: Ensure the final `prd.md` correctly links to the prototype (e.g., `![<prototype_name>](./prototypes/<prototype_name>.html)`).

d. **Report to User**: Inform the user of the successful creation and provide the path.
> "I have successfully created the PRD and a simple prototype. You can find them here: `docs/prds/v1.0.0-user-auth/`"