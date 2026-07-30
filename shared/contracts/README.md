# FaultWatch Shared Contracts

이 경로는 차량 신호, 진단 결과, AI 설명 요청/응답 계약을 저장합니다.

목표:
- 앱과 향후 벤치 브리지 사이의 공통 언어 정의
- Fake provider와 real provider가 같은 shape를 유지
- deterministic engine과 AI layer를 명확히 분리

현재 예시:
- `examples/diagnostic-finding.json`
- `examples/ai-summary-request.json`
- `examples/ai-summary-response.json`
