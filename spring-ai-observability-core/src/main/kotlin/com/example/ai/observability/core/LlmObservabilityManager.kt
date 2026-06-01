package com.example.ai.observability.core

class LlmObservabilityManager(
    private val requestInterceptors: List<LlmRequestInterceptor> = emptyList(),
    private val responseInterceptors: List<LlmResponseInterceptor> = emptyList()
) {
    fun wrapRequest(request: LlmRequest): LlmRequest {
        var current = request
        requestInterceptors.forEach { current = it.intercept(current) }
        return current
    }

    fun wrapResponse(response: LlmResponse): LlmResponse {
        var current = response
        responseInterceptors.forEach { current = it.intercept(current) }
        return current
    }
}
