# Project Coding Guide

This document outlines the **project-specific** coding conventions, architectural rules, and patterns. For any rules not specified here, please adhere to the standard best practices and idioms of the respective programming language.

---
## 1. General Principles

- **Clarity over cleverness**: Code should be written to be easily understood by other developers.
- **DRY (Don't Repeat Yourself)**: Avoid duplicating code. Use functions, classes, or modules to promote reusability.

---
## 2. Project-Specific Naming Rules (Overrides)

*Example: All rpc classes must end with the `Rpc` suffix (e.g., `UserRpc`).*

- **[TODO]**: Add your project's custom naming rules here.

---
## 3. Project-Specific Architecture Rules

*Example: The `services` layer is not allowed to directly access the `repositories` of another domain. It must go through the other domain's service layer.*

- **[TODO]**: Define your project's architectural constraints and dependency rules here.

---
## 4. API Design

*Example: All successful `POST` requests must return a `201 Created` status code with a `Location` header.*

- **[TODO]**: Specify your project's API endpoint, request, and response conventions here.