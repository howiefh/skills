package com.example.facade

import spock.lang.Specification
import spock.lang.Subject
import com.example.touch.SpockBaseTest // Remove or Change based on guide
import org.spockframework.spring.SpringBean
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.jdbc.Sql
import spock.lang.Unroll
import org.springframework.transaction.annotation.Transactional

/**
 * Integration Test Template
 *
 * ADJUSTMENT REQUIRED:
 * 1. Replace @SpockBaseTest with the project's actual 'Base Test Class' or 'Base Test Annotation'  found in test-guide.md.
 * 2. Adjust @Sql path to match the 'Data Script Directory' in test-guide.md (relative to classpath).
 */
@SpockBaseTest // <--- CHANGE THIS based on test-guide.md
@Subject(TargetFacadeImpl)
@Sql(scripts = "classpath:db/data_[target_module].sql") // <--- CHANGE THIS based on test-guide.md
class TargetFacadeImplTest extends Specification {

    // 1. Inject Real Bean (Internal dependencies are auto-wired)
    @Autowired
    TargetFacadeImpl targetFacade

    // 2. Mock ONLY external system boundaries
    @SpringBean
    ExternalRpc externalRpc = Mock() // RPC Interface

    def setup() {
    }

    @Unroll
    @Transactional
    def "test business flow: #scenario"() {
        given: "Prepare request"
        def request = new RequestDto(id: id)

        and: "Mock external behavior"
        externalRpc.call(_) >> rpcResult

        when: "Invoke real method"
        def result = targetFacade.process(request)

        then: "Verify result (Real DB interaction included)"
        result.success == expected

        where:
        scenario | id  | rpcResult || expected
        "Ok"     | 1   | true      || true
        // Add more test cases as needed (include happy path, edge cases, error handling, and state transitions)
    }
}