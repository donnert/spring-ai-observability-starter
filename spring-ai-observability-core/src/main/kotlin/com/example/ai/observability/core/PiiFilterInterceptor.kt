package com.example.ai.observability.core

class PiiFilterInterceptor(private val piiPatterns: List<Regex> = defaultPatterns) : LlmRequestInterceptor {
    
    companion object {
        val defaultPatterns = listOf(
            Regex("""\b\d{3}-\d{2}-\d{4}\b"""), // SSN
            Regex("""\b[\w\.-]+@[\w\.-]+\.\w{2,4}\b""") // Email
        )
    }

    override fun intercept(request: LlmRequest): LlmRequest {
        var maskedPrompt = request.prompt
        piiPatterns.forEach { pattern ->
            maskedPrompt = maskedPrompt.replace(pattern, "[MASKED]")
        }
        return request.copy(prompt = maskedPrompt)
    }
}
