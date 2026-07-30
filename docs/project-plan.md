# FaultWatch IVI Project Plan

## 1. 프로젝트 개요

`FaultWatch IVI`는 AAOS 위에서 동작하는 차량 결함진단 플랫폼 포트폴리오 프로젝트입니다.

이 프로젝트의 목표는 단순 경고 앱이 아니라 아래를 공통 프레임워크로 설계하는 것입니다.

- 차량 신호 수집
- 진단 피처 계산
- 결정론 진단 엔진
- AI 기반 자연어 설명
- 운전자/정비용 UI
- 온디바이스 AI 확장 seam

## 2. 핵심 문제 정의

일반적인 차량 진단 데모는 아래 한계가 있습니다.

- 단일 임계치 경고만 보여준다
- `CarPropertyManager` 값을 읽는 앱 수준에 머문다
- 원시 로그를 AI에게 바로 맡겨 설계가 불안정하다
- 오프라인 동작 전략이 없다

`FaultWatch IVI`는 이를 아래 구조로 바꿉니다.

- 표준 차량 속성과 vendor 속성을 하나의 상태 계층으로 수집
- 시계열 기반 결정론 진단을 먼저 수행
- AI는 그 결과를 1줄 요약과 대화형 설명으로만 확장
- 향후 온디바이스 AI로 교체 가능한 추상화 계층을 유지

## 3. 대표 시나리오

1. 차량에서 휠별 타이어 압력과 외기온을 읽는다.
2. 피처 추출 계층이 압력 변화율과 온도 상관을 계산한다.
3. 결정론 엔진이 `cold_weather_drop`과 `rapid_leak_suspected`를 구분한다.
4. AI 설명 계층이 운전자용 1줄 설명을 만든다.
5. 정비 요약과 로그 payload를 별도 계약 형식으로 저장한다.

## 4. 단계별 목표

### Step 1
- 자동차 진단 플랫폼 구조 문서화
- `Android - Linux - ECU` 오해를 피하는 올바른 VHAL 중심 구조 확정

### Step 2
- 앱 shell, navigation, build, API contract, module 역할 정의
- `VehicleSignalProvider`, `DiagnosticEngine`, `AiSummaryService` 인터페이스 초안

### Step 3
- design-system, 차량용 텍스트 안내, 상태별 톤앤매너 고정

### Step 4
- Fake AI 연동으로 1줄 진단 설명 출력
- 로컬 모델/클라우드 모델 교체 seam 문서화

### Step 5
- 온디바이스 AI 발전 방향 정의
- 모델 런타임, 벤치 구조, 성능/지연 측정 전략 수립

## 5. 완료 정의

최소 완료본:
- AAOS 앱 빌드 가능
- 구조 문서와 계약 문서 존재
- Fake 진단 결과를 앱에서 탐색 가능
- AI 요약 1줄이 UI에 표시됨

강한 포트폴리오 버전:
- Fake VHAL 또는 벤치 브리지 연동
- 결정론 진단 엔진 구현
- 온디바이스 AI 요약
- 레이턴시/품질 측정 결과 제시
