# Spring AI Observability Starter

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.22-blue.svg)](https://kotlinlang.org/)

Spring AI Observability Starter는 스프링 부트 애플리케이션에서 대규모 언어 모델(LLM) 사용을 투명하게 모니터링하고 관리하기 위한 오픈소스 라이브러리입니다. 

엔터프라이즈 환경에서 AI 도입이 가속화됨에 따라, 토큰 사용량 추적, 비용 관리, 그리고 보안 가버넌스는 필수적인 요소가 되었습니다. 이 프로젝트는 개발자가 복잡한 설정 없이도 AI 호출에 대한 강력한 관측성(Observability)을 확보할 수 있도록 돕습니다.

## 🚀 주요 기능

- **자동 구성(Auto-configuration):** 설정 한 줄로 즉시 시작하는 LLM 요청/응답 인터셉터.
- **분산 트레이싱(Tracing):** OpenTelemetry 및 Micrometer Tracing 연동을 통한 LLM 호출 추적.
- **메트릭 모니터링(Metrics):** Micrometer 기반의 토큰 사용량, 지연 시간(Latency), 성공률 지표 수집.
- **가버넌스 필터(Governance):** 프롬프트 인젝션 방어 및 민감 정보(PII) 마스킹을 위한 확장 가능한 필터 구조.

## 📦 설치 방법

현재 개발 중인 단계입니다. 로컬에서 빌드하여 사용하시려면 아래 명령어를 실행하세요.

```bash
./gradlew publishToMavenLocal
```

그 후, 프로젝트의 `build.gradle.kts`에 의존성을 추가합니다.

```kotlin
dependencies {
    implementation("com.example.ai:spring-ai-observability-spring-boot-starter:0.1.0-SNAPSHOT")
}
```

## 🛠️ 사용법

`application.yml` 파일에서 간단하게 활성화할 수 있습니다.

```yaml
spring:
  ai:
    observability:
      enabled: true
      tracing:
        enabled: true
      metrics:
        enabled: true
```

## 🤝 기여하기

프로젝트에 기여하고 싶으시다면 [CONTRIBUTING.md](./CONTRIBUTING.md) 파일을 확인해 주세요. 모든 종류의 기여(이슈 보고, 기능 제안, 코드 수정)를 환영합니다!

## 📄 라이선스

이 프로젝트는 Apache License 2.0에 따라 라이선스가 부여됩니다. 자세한 내용은 [LICENSE](./LICENSE) 파일을 참조하세요.

---

*이 프로젝트는 소프트웨어 생태계의 핵심적인 오픈소스 프로젝트를 지원하는 OpenAI Codex for OSS 프로그램의 지원을 목표로 개발되고 있습니다.*
