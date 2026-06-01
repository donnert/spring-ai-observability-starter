package com.example.ai.observability.core

interface LlmRequestInterceptor {
    fun intercept(request: LlmRequest): LlmRequest
}

interface LlmResponseInterceptor {
    fun intercept(response: LlmResponse): LlmResponse
}

data class LlmRequest(
    val model: String,
    val prompt: String,
    val metadata: Map<String, Any> = emptyMap()
)

data class LlmResponse(
    val content: String,
    val usage: TokenUsage?,
    val metadata: Map<String, Any> = emptyMap()
)

data class TokenUsage(
    val promptTokens: Int,
    val completionTokens: Int,
    val totalTokens: Int
)
