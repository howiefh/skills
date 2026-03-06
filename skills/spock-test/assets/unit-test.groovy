package com.example.util

import spock.lang.Specification

class StringUtilTest extends Specification {

    def "test string manipulation"() {
        expect:
        StringUtil.process(input) == expected

        where:
        input    || expected
        "hello"  || "HELLO"
        null     || null
    }
}