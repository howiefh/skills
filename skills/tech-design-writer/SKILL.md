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

This phase has four sub-steps.

#### 2.1 Requirement Understanding
- Read the PRD or requirement document
- Extract: business goals, user stories, acceptance criteria
- Identify: what's in scope vs out of scope

#### 2.2 Pattern Analysis
- **Search for existing implementations**: Use search code tool to find similar features
- **Identify patterns**: What existing code patterns apply?
- **Check `openspec/specs/**`: Review any existing specifications for constraints

#### 2.3 Gap Detection
- Compare new requirements against existing patterns
- Identify: What new components needed? What can be reused?
- Document: Technical decisions and trade-offs

#### 2.4 Conflict Detection
- Check if new requirements contradict existing implementation
- Identify potential integration issues
- Plan: How to handle backwards compatibility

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

### 5. Quality Checklist (MANDATORY)

Before writing the final document, verify:

- [ ] Background section explains WHY this change is needed
- [ ] All user stories have corresponding technical approach
- [ ] Flow diagrams cover main flows (happy path)
- [ ] Error scenarios are considered
- [ ] Data model changes are specified (CREATE/ALTER)
- [ ] API design covers: endpoint, method, request/response format
- [ ] Integration points (RPC/MQ/Database) are documented
- [ ] Security considerations addressed
- [ ] Performance implications considered

If any item is missing: Add it before proceeding.

### 6. Final Output

-   **Write Document**: Generate the full markdown file (default: `docs/trds/<name>/tech-design.md` The `<name>` is derived from the feature name).

### 7. Verification Before Delivery

Before reporting completion:

1. **Read your generated document**
2. **Verify all sections have substantive content** (not just placeholders)
3. **Check PlantUML syntax** (run through PlantUML viewer or validator)
4. **Confirm file paths are correct**

Only then report: 
> "Technical design document created at <path>, <N> sections verified."

## Guardrails

**NEVER:**

- Skip Step 2 (Deep Analysis) - always analyze existing code first
- Copy patterns from other projects without checking compatibility
- Assume existing APIs work without verifying their current implementation
- Proceed with ambiguous requirements (must clarify first)
- Design without considering backwards compatibility

**If you catch yourself doing any of these: STOP and complete the step properly.**

## Assets

-   [`assets/technical_design_template.md`](assets/technical_design_template.md): Standard template for technical design documents.