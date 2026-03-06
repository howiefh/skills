---
name: tech-design-writer
description: Comprehensive technical design document generator. Use when you need to transform raw requirements (from markdown or URL) into a standardized technical design document, handling ambiguity clarification and adherence to project architecture.
---

# Technical Design Writer

This skill automates the creation of high-quality technical design documents by bridging the gap between business requirements and technical implementation.

## Workflow

### 1. Requirement Collection

-   **Ask for Input**: Request the requirement document (local file path or URL).
-   **Process Input**:
    -   **URL**: Execute fetch <url> to download content into `docs/prds/<version-requirement name>/prd.md`.
    -   **Local File**: Read content directly.

### 2. Deep Analysis & Contextualization

-   **Understand Requirements**: Synthesize core goals and scope.
-   **Analyze Codebase**: Use search code tool to identify relevant existing components, data models, and API endpoints.
-   **Check Specifications**: Review `openspec` documentation in `openspec/specs/` for architectural constraints.
-   **Detect Conflicts**: Identify contradictions between new requirements and existing implementation.

### 3. Interactive Clarification

-   **Identify Ambiguities**: Pinpoint missing details or unclear logic.
-   **Resolve Doubts**: Present a consolidated list of questions to the user.
-   **Iterate**: Update understanding based on user feedback until all blockers are resolved.

### 4. Document Generation

-   **Load Template**: Read [`assets/technical_design_template.md`](assets/technical_design_template.md).
-   **Draft Content**:
    -   **Background**: Summarize business context.
    -   **Use Cases**: Generate PlantUML actor/use-case diagrams.
    -   **Flow Diagrams**: Generate PlantUML sequence/activity diagrams for key processes.
    -   **Data Model**: Design SQL schema changes (CREATE/ALTER).
    -   **API Design**: Define new or modified endpoints.
-   **Review**: ensure alignment with project standards and clarified requirements.

### 5. Final Output

-   **Write Document**: Generate the full markdown file (default: `docs/trds/<name>/tech-design.md` The `<name>` is derived from the feature name).

## Assets

-   [`assets/technical_design_template.md`](assets/technical_design_template.md): Standard template for technical design documents.