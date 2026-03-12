# Test Guide

## 1. Project Topology
- **Test Location Strategy**: [Co-located | Separate Module]
- **Target Test Module**: [Name of the module where tests are/should be located]
- **Test Source Root**: [Relative path, e.g., "app-core/src/test/groovy" or "src/test/java"]
- **Test Resource Root**: [Relative path, e.g., "app-core/src/test/resources"]

## 2. Infrastructure
- **Base Test Class/Annotation**: [Full Class Name or Annotation, e.g., "com.example.common.SpockBaseTest" OR "@com.example.test.SpockTest"]
    - *Note: Extend this class OR add this annotation for all Integration Tests.*
- **Context Configuration**: [e.g., "Loads ApplicationContext", "Mock MVC"]

## 3. Database Strategy
- **Schema File Path**: [Path to schema.sql, e.g., "app-dao/src/main/resources/sql/schema.sql"]
- **Data Script Directory**: [Directory for INSERT scripts, e.g., "app-core/src/test/resources/db/"]
    - *Note: Generate `data_[feature].sql` files here.*

## 4. Project Boundaries

### External Boundaries (MUST Mock with @SpringBean)
*Identify dependencies that cross system boundaries. These must be mocked.*
- **RPC/Feign Clients**: [List packages/interfaces, e.g., `com.remote.api.*`, `*Rpc`, `*FeignClient`]
- **Message Queues**: [e.g., `Producer`, `*MessageSender`]
- **3rd Party APIs**: [e.g., HTTP Clients, SDKs]

### Internal Boundaries (DO NOT Mock)
*Identify core business logic components. These must execute real code.*
- **Managers/Services**: [List packages, e.g., `com.myproject.service.*`, `*Manager`]
- **Helpers/Utils**: [e.g., `*Helper`, `*Util` (if Spring beans)]
- **Data Access**: [e.g., `*DAO`, `*Mapper`, `*Repository`]

### Mocking Strategy Example
```groovy
@SpockBaseTest // Or your project's annotation
@Subject(TargetService)
class TargetServiceTest extends Specification {
    // INTERNAL: Inject real bean to test actual logic
    @Autowired
    TargetService targetService
    
    // INTERNAL: Auto-wired deep dependency (Do NOT mock Manager/DAO)
    // Spring context will handle this automatically
    
    // EXTERNAL: Mock system boundary
    @SpringBean
    RemoteRpcService remoteRpcService = Mock() 
}
```

## 5. Maven Command
- **Run Tests**:
```bash
/bin/sh -l -c "mvn test -Dlogging.level.root=ERROR -Dtest=[FullyQualifiedClassName] -pl [MavenSubModule] -q -B && echo 'Test Passed'"
```