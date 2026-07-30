# Step 4 - Basic AI Summary

## 목표

먼저 "AI가 붙어 있다"를 안전한 수준에서 증명한다.

## 원칙

- AI는 판정 엔진이 아니다
- AI 입력은 구조화된 finding만 사용한다
- 1차 버전은 fake/local summary부터 시작한다

## 구현 순서

1. `DiagnosticFinding` 하나를 고정 값으로 만든다
2. `AiSummaryService`가 1줄 문장을 만든다
3. 앱 `AI Summary` 화면에 출력한다
4. 이후 local/cloud adapter seam으로 분리한다

## 예시 출력

`Front-left tire pressure is falling too fast to blame on cold weather alone.`
