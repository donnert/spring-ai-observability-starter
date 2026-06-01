package com.example.ai.observability.autoconfigure

import com.example.ai.observability.core.LlmObservabilityManager
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.boot.autoconfigure.AutoConfigurations
import org.springframework.boot.test.context.runner.ApplicationContextRunner

class LlmObservabilityAutoConfigurationTest {

    private val contextRunner = ApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(LlmObservabilityAutoConfiguration::class.java))

    @Test
    fun `should register manager when enabled`() {
        contextRunner
            .withPropertyValues("spring.ai.observability.enabled=true")
            .run { context ->
                assertThat(context).hasSingleBean(LlmObservabilityManager::class.java)
            }
    }

    @Test
    fun `should not register anything when disabled`() {
        contextRunner
            .withPropertyValues("spring.ai.observability.enabled=false")
            .run { context ->
                assertThat(context).doesNotHaveBean(LlmObservabilityManager::class.java)
            }
    }
}
