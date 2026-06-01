package com.example.ai.observability.core

import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Tag

class MetricsInterceptor(private val meterRegistry: MeterRegistry) : LlmResponseInterceptor {
    override fun intercept(response: LlmResponse): LlmResponse {
        response.usage?.let { usage ->
            val tags = listOf(
                Tag.of("model", response.metadata["model"]?.toString() ?: "unknown")
            )
            
            meterRegistry.counter("llm.tokens.prompt", tags).increment(usage.promptTokens.toDouble())
            meterRegistry.counter("llm.tokens.completion", tags).increment(usage.completionTokens.toDouble())
            meterRegistry.counter("llm.tokens.total", tags).increment(usage.totalTokens.toDouble())
        }
        return response
    }
}
