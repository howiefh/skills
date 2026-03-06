# Phase 1: Unit Test Generation

## Purpose
Generate isolated unit tests for utility classes, helpers, and POJOs without Spring context.

## Reference Template
[`@/assets/TargetUtilTest.groovy`](../assets/TargetUtilTest.groovy)

## Generation Steps

### 1. Analyze Target Class
- Identify the utility/helper class to test
- List public methods and their signatures
- Understand input parameters and expected outputs

### 2. Create Test Class
- Create a simple Spock Specification
- **STRICTLY FORBIDDEN**: **DO NOT** use `@SpockBaseTest` or any Spring annotations
- Use standard Spock structure: `setup()`, `expect:`, `where:` blocks

### 3. Define Test Scenarios
- Focus on input/output verification
- Use `where:` block for data-driven testing when appropriate
- Cover edge cases and boundary conditions

### 4. Dependencies
- Use Spock's `Mock()` only if absolutely necessary
- Prefer pure logic testing over dependency mocking
- Keep tests isolated and fast

### 5. Best Practices
- No database connections
- No Spring context loading
- Fast execution (sub-second)
- Clear assertion messages