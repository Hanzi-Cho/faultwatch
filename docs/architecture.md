# FaultWatch IVI Architecture

## 1. 기준 아키텍처

이 프로젝트의 기준은 `안드로이드 - 리눅스 - ECU` 직렬 모델이 아니라 아래 구조입니다.

```text
ECU / Sensor / Domain Controller
    -> Vehicle Network(CAN / Ethernet)
    -> Vehicle HAL Provider
    -> CarService
    -> CarPropertyManager
    -> FaultWatch App / Diagnostic Service
    -> AI Summary Layer
    -> Driver HMI / Service HMI / Export
```

## 2. 핵심 설계 원칙

- 차량 신호 수집과 UI를 직접 결합하지 않는다
- 원시 시계열 판정은 결정론 엔진이 담당한다
- AI는 설명과 요약만 담당한다
- 안전 판단 최종 결정은 AI에게 맡기지 않는다
- 오프라인 동작이 가능한 구조를 우선한다

## 3. 계층 정의

### 3.1 Vehicle Signal Layer

역할:
- 표준 property와 vendor property 수집
- fake/debug/real 공급원을 동일 인터페이스 뒤에 배치

핵심 인터페이스:
- `VehicleSignalProvider`
- `VehicleSignalSnapshot`
- `VehicleSignalHistory`

### 3.2 Feature Extraction Layer

역할:
- 압력 변화율
- 온도 보정 편차
- 휠 간 불균형
- 배터리 전압 강하 패턴

핵심 객체:
- `DerivedFeature`
- `FeatureWindow`
- `AnomalyCandidate`

### 3.3 Deterministic Diagnostic Engine

역할:
- 규칙 기반 또는 경량 모델 기반 진단
- `rapid_leak_suspected`
- `cold_weather_pressure_drop`
- `battery_degradation_suspected`

핵심 출력:
- `DiagnosticFinding`
- `DiagnosticSeverity`
- `RecommendedAction`

### 3.4 AI Summary Layer

역할:
- 1줄 요약
- 운전자용 설명
- 정비 인계 요약
- 대화형 QA 확장

중요 제약:
- 원시 로그 직접 판정 금지
- 구조화된 finding만 입력으로 사용

### 3.5 HMI Layer

역할:
- 운전자 경고
- 정비 상세
- 이벤트 로그 브라우징
- 향후 서비스센터 export

## 4. 권장 모듈 구조

```text
faultwatch
  ├─ app/automotive
  ├─ docs
  ├─ design-system
  ├─ shared/contracts
  └─ dashboard/web
```

앱 내부 권장 패키지:

```text
app
  ├─ app
  ├─ feature/root
  ├─ feature/diagnostics
  ├─ data/ai
  ├─ core/model
  ├─ core/vehicle
  └─ core/diagnostics
```
