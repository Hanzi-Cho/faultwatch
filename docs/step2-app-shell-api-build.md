# Step 2 - App Shell, API, Build

## 목표

문서 단계에서 멈추지 않고, AAOS 앱 shell과 계약 중심 구조를 동시에 세운다.

## 포함 범위

- root Gradle build
- `:app:automotive` 모듈
- 최소 navigation screen
- shared contract 예시
- fake AI summary provider

## 앱 구조

기본 화면:
- `Home`
- `Architecture`
- `Contracts`
- `AI Summary`
- `Roadmap`

## API / Contract 초안

핵심 계약:
- `VehicleSignalSnapshot`
- `DiagnosticFinding`
- `AiSummaryRequest`
- `AiSummaryResponse`

## 완료 기준

- `gradlew.bat :app:automotive:assembleDebug` 성공
- 홈 화면에서 각 섹션 탐색 가능
- AI 섹션에서 1줄 요약 출력
