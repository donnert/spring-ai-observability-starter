package com.example.ai.observability.core

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PiiFilterInterceptorTest {

    private val interceptor = PiiFilterInterceptor()

    @Test
    fun `should mask email and ssn`() {
        val prompt = "My email is test@example.com and my SSN is 123-45-6789."
        val request = LlmRequest(model = "gpt-4", prompt = prompt)
        
        val intercepted = interceptor.intercept(request)
        
        assertEquals("My email is [MASKED] and my SSN is [MASKED].", intercepted.prompt)
    }

    @Test
    fun `should not mask normal text`() {
        val prompt = "Hello world!"
        val request = LlmRequest(model = "gpt-4", prompt = prompt)
        
        val intercepted = interceptor.intercept(request)
        
        assertEquals("Hello world!", intercepted.prompt)
    }
}
