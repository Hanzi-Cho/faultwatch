# Step 5 - On-Device AI Evolution

## 목표

Fake summary를 넘어서, 진짜 온디바이스 AI가 왜 필요한지와 어떻게 붙일지를 구조적으로 정의한다.

## 온디바이스 AI가 필요한 이유

- 무연결 환경 대응
- 차량 데이터 프라이버시 보호
- 짧은 지연 시간
- 개인 차량 baseline 기반 설명 가능

## 권장 발전 순서

1. fake summary provider
2. local rule-to-text adapter
3. small local model adapter
4. on-device LLM runtime
5. voice / interactive explanation

## 런타임 후보

- `MediaPipe LLM Inference`
- `llama.cpp` Android
- 실기기 환경에서는 OEM AI runtime 또는 Gemini Nano 계열 검토

## 성능 지표

- summary generation latency
- cold start time
- memory footprint
- battery overhead
- offline success rate

## 주의점

- AI가 안전 임계 판단을 덮어쓰면 안 된다
- 모델 부재 시 deterministic summary fallback이 반드시 있어야 한다
