package com.example.util

import spock.lang.Specification

class TargetUtilTest extends Specification {

    def "test string manipulation"() {
        expect:
        TargetUtil.process(input) == expected

        where:
        input    || expected
        "hello"  || "HELLO"
        null     || null
        // Add more test cases as needed (include happy path, edge cases, error handling, and state transitions)
    }
}