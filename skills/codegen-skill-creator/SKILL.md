---
name: codegen-skill-creator
description: Scans a project's Facade implementation to reverse-engineer its architecture and generate a reusable "Code Generation Skill" that accepts DDL, Technical Docs, or Requirements as input. Use this when you want to create a new Skill that automates the creation of vertical slices (Facade -> Service -> DAO) based on an existing, proven pattern in your codebase.
---

# Codegen Skill Creator

This skill analyzes a reference Facade implementation to understand your project's architecture, then generates a custom Skill that can replicate that structure for new features.

## Architecture Scope (Terminology)

### 1. Facade (The Entry Point)
A **Facade** is the outermost exposure layer of a functional unit. It is not limited to specific protocols but includes any component that triggers business logic, such as:
- **Synchronous API**: Web Controllers (REST/MVC), Dubbo/JSF Providers (RPC).
- **Asynchronous Triggers**: MQ Consumers (Message Listeners), Event Bus Subscribers.
- **Automated Tasks**: Scheduled Jobs (Cron/ElasticJob/EasyJob).
- **Other Proxies**: Gateway Handlers, GraphQL Resolvers.

### 2. The Vertical Slice (The Chain)
The "Vertical Slice" refers to the complete **Dependency Trace** starting from the Facade. 
- **The Depth is dynamic**: It follows the injection chain (Facade -> Service -> Manager -> Dao).
- **The Termination (Sink) is adaptive**: The chain ends whenever it reaches a **Persistence Layer** (DAO/Mapper) OR an **External Integration Point** (RPC Client/HTTP Client/MQ Producer).

## Workflow

1.  **Input Collection**
    -   Ask for the **Reference Facade Implementation Class** (fully qualified name).
    -   (Optional) Ask for the **Target Skill Name** (default: `generated-facade-skill`).

2.  **Deep Chain Analysis**
    -   **Locate Source**: Find the source file of the reference Facade Impl.
    -   **Analyze Structure**:
        -   Identify the **Module Structure** (relative paths for Facade API, Facade Impl, Service, DAO, Domain).
        -   Identify **Naming Conventions** (e.g., `*FacadeImpl`, `*Service`, `*Mapper`).
    -   **Trace Dependencies** (The "Vertical Slice"): Recursively follow the call graph until a Terminal Component is reached.
        -   **Interface**: The Facade Interface and DTOs (Request/Response).
        -   **Facade Component**: Including but not limited to JSF providers, JMQ consumers, Jobs, and Web Controllers.
        -   **Service Component**: Injected Services or Managers.
        -   **Terminal Component**: Data Layer (DAOs, Mappers, and Domain Entities) OR External Service Client (RPC/HTTP).
        -   **Configuration**: Spring XML/Annotations, Mapper XMLs.
        -   **Tests**: Associated Unit/Integration tests.

3.  **Template Abstraction**
    -   For each component in the chain:
        -   Read the file content.
        -   **Generalize**: Replace specific business terms with placeholders (e.g., `{{EntityName}}`, `{{PackageName}}`).
        -   **Preserve Structure**: Keep annotations, imports, and base class extensions.

4.  **Skill Generation**
    -   Create the directory structure for the new skill.
    -   **Generate Assets**: Save the generalized code as Liquid/Handlebars templates in `assets/`.
    -   **Generate Manifest**: Create `SKILL.md` for the new skill, defining the prompt to usage these assets.

## Implementation Guide

### Phase 1: Deep Chain Analysis

1.  **Locate & Read**: Use search codebase tool to find and read the Reference Facade Class.
2.  **Trace Dependencies**: Recursively find and read the source code for:
    -   **Facade Interface** (implemented interface)
    -   **Service/Manager** (injected fields)
    -   **DAO/Mapper** (used in Service)
    -   **Domain Entity** (used in DAO/Mapper)
    -   **DTOs** (method arguments/return types)

### Phase 2: Abstraction Strategy

Transform the specific code into generic templates using these rules:
-   **Entity Name**: Replace `UserCoupon` with `{{Entity}}`.
-   **Variable Name**: Replace `userCoupon` with `{{entity}}`.
-   **Package**: Replace `com.example...` with `{{basePackage}}...`.
-   **Preserve**: Annotations, imports (generic ones), and structural logic.
-   **Dynamic Content**: For fields and methods specific to the business logic, instruct the target skill to **adapt** them based on the input DDL/Requirement, rather than creating complex template loops.

### Phase 3: Skill Generation

Generate the new skill in `skills/code-generator/`:

1.  **Generate Assets**: Save the abstracted code as templates in `assets/java/` and `assets/xml/`.
    -   Example: `assets/java/FacadeImpl.java`, `assets/xml/Mapper.xml`.
2.  **Generate SKILL.md**:
    -   Read [`assets/code_generator_skill_template.md`](assets/code_generator_skill_template.md).
    -   **Resolve Paths**: Replace path placeholders (e.g., `{{facade_impl_module_path}}`) with the **actual relative paths** discovered in Phase 1 (e.g., `marketing-facade/src/main/java`).
    -   **Write File**: Save the fully resolved content to `skills/code-generator/SKILL.md`.

## Prerequisites for the Reference Class
The reference class provided by the user should be a **clean, standard implementation** that represents the desired pattern for future code.