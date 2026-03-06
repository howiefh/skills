# Mocking Decision Checklist

**STOP AND THINK BEFORE MOCKING ANY DEPENDENCY**

Use this checklist for EVERY field in the class you are testing and its recursive dependencies.

## The "Is it My Code?" Test

For each dependency `Candidate`:

1.  **Is this class part of the current project (source code)?**
    - [ ] Yes -> **GO TO STEP 2**
    - [ ] No (It's a library, RPC client, SDK) -> **MOCK IT** (`@SpringBean`)

2.  **Is this class a Core Business Logic Component?**
    - (e.g., Service, Manager, Helper, Handler, Strategy)
    - [ ] Yes -> **DO NOT MOCK**. Let the real code run.
    - [ ] No -> **GO TO STEP 3**

3.  **Is this class a Data Access Object?**
    - (e.g., DAO, Repository, Mapper)
    - [ ] Yes -> **DO NOT MOCK**. Use H2 Database + `@Sql`.
    - [ ] No -> **GO TO STEP 4**

4.  **Is this class an External System Boundary?**
    - (e.g., FeignClient, RpcService, MessageProducer)
    - [ ] Yes -> **MOCK IT** (`@SpringBean`)
    - [ ] No -> **Ask User** (Ambiguous case)

---

## Quick Reference Table

| Component Type | Action | Why? |
| :--- | :--- | :--- |
| **Service / Manager** | **DO NOT Mock** | We want to test the orchestration logic. |
| **DAO / Mapper** | **DO NOT Mock** | We want to verify SQL and DB constraints. |
| **Helper / Util** | **DO NOT Mock** | It's part of the internal logic. |
| **RPC Client** | **Mock** | We don't want network calls in tests. |
| **MQ Producer** | **Mock** | We don't want to send real messages. |
| **Feign Client** | **Mock** | External HTTP dependency. |
