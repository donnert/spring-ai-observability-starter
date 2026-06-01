package com.example.ai.observability.autoconfigure

import com.example.ai.observability.core.LlmRequestInterceptor
import com.example.ai.observability.core.LlmResponseInterceptor
import com.example.ai.observability.core.MetricsInterceptor
import com.example.ai.observability.core.PiiFilterInterceptor
import io.micrometer.core.instrument.MeterRegistry
import org.springframework.boot.autoconfigure.AutoConfiguration
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean

@AutoConfiguration
@ConditionalOnProperty(prefix = "spring.ai.observability", name = ["enabled"], evenIfMissing = true)
@EnableConfigurationProperties(LlmObservabilityProperties::class)
class LlmObservabilityAutoConfiguration {

    @Bean
    @ConditionalOnProperty(prefix = "spring.ai.observability.metrics", name = ["enabled"], evenIfMissing = true)
    @ConditionalOnClass(MeterRegistry::class)
    @ConditionalOnMissingBean
    fun metricsInterceptor(meterRegistry: MeterRegistry): MetricsInterceptor {
        return MetricsInterceptor(meterRegistry)
    }

    @Bean
    @ConditionalOnProperty(prefix = "spring.ai.observability.governance", name = ["pii-masking"], evenIfMissing = true)
    @ConditionalOnMissingBean
    fun piiFilterInterceptor(): PiiFilterInterceptor {
        return PiiFilterInterceptor()
    }
    
    @Bean
    @ConditionalOnMissingBean
    fun llmObservabilityManager(
        requestInterceptors: List<LlmRequestInterceptor>,
        responseInterceptors: List<LlmResponseInterceptor>
    ): com.example.ai.observability.core.LlmObservabilityManager {
        return com.example.ai.observability.core.LlmObservabilityManager(requestInterceptors, responseInterceptors)
    }
}
