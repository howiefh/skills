---
name: code-generator
description: Generates a complete vertical slice (Facade, Service, Manager, DAO) based on the {{reference_class}} pattern. Supports input from Technical Documents, DDL, or Requirements.
---

# Code Generator

This skill generates a complete vertical slice for the {{project_name}} project, strictly following the architecture defined by `{{reference_class}}`. It accepts technical designs, DDLs, or requirement descriptions as input.

## Workflow

1.  **Input Analysis**
    -   Accept input from the user (DDL, Tech Doc, or Requirement).
    -   **Analyze** the input to extract:
        -   **Entity Name** (e.g., `UserCoupon`).
        -   **Fields** (Name, Type, Comment).
        -   **Business Logic Requirements**.

2.  **Code Generation**
    -   Generate code for each layer using the **Reference Templates**.
    -   **Adapt** the templates to the extracted Entity Model (fields, types) while preserving the Reference architecture.

## Prerequisites
-   **Entity Model**: Extracted from user input (DDL/Doc).
-   **Base Package**: `{{basePackage}}` (default).

## Step-by-Step Guide

### 0. Analyze Input
-   **Action**: Analyze the provided DDL, Technical Document, or Requirement.
-   **Output**: Define the `Entity Name` and `Field List` (Type, Name, Comment) to be used in generation.

### 1. Generate Domain Entity
-   **Location**: `{{domain_module_path}}/{{Entity}}.java`
-   **Description**: Generate the entity class based on the **Input Field List**.
-   **Reference Template**: [Entity](assets/java/Entity.java) (Use as structural pattern)

### 2. Generate DAO Interface
-   **Location**: `{{dao_module_path}}/{{Entity}}Dao.java`
-   **Description**: Create the DAO interface.
-   **Reference Template**: [DAO](assets/java/DAO.java)

### 3. Generate MyBatis Mapper XML
-   **Location**: `{{dao_resource_path}}/mapper/{{Entity}}Mapper.xml`
-   **Description**: Create the Mapper XML file.
-   **Reference Template**: [Mapper XML](assets/xml/Mapper.xml)

### 4. Generate Service Interface
-   **Location**: `{{service_module_path}}/{{Entity}}Service.java`
-   **Description**: Create the service interface.
-   **Reference Template**: [Service Interface](assets/java/Service.java)

### 5. Generate Service Implementation
-   **Location**: `{{service_module_path}}/impl/{{Entity}}ServiceImpl.java`
-   **Description**: Create the service implementation, injecting the DAO.
-   **Reference Template**: [Service Impl](assets/java/ServiceImpl.java)

### 6. Generate Facade Interface
-   **Location**: `{{facade_api_module_path}}/{{Entity}}Facade.java`
-   **Description**: Create the facade interface.
-   **Reference Template**: [Facade Interface](assets/java/FacadeInterface.java)

### 7. Generate Facade Implementation
-   **Location**: `{{facade_impl_module_path}}/impl/{{Entity}}FacadeImpl.java`
-   **Description**: Create the facade implementation, injecting the Service.
-   **Reference Template**: [Facade Impl](assets/java/FacadeImpl.java)
