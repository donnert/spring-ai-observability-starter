package com.example.ai.observability.autoconfigure

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "spring.ai.observability")
data class LlmObservabilityProperties(
    val enabled: Boolean = true,
    val metrics: MetricsProperties = MetricsProperties(),
    val tracing: TracingProperties = TracingProperties(),
    val governance: GovernanceProperties = GovernanceProperties()
)

data class MetricsProperties(
    val enabled: Boolean = true
)

data class TracingProperties(
    val enabled: Boolean = true
)

data class GovernanceProperties(
    val enabled: Boolean = true,
    val piiMasking: Boolean = true
)
