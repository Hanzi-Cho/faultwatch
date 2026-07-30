# FaultWatch IVI

AAOS 기반 결함진단 플랫폼 포트폴리오 프로젝트입니다.

현재 상태:
- 프로젝트 방향과 단계별 문서 골격 작성 완료
- `Car App Library` 기반 최소 탐색 앱 골격 생성 완료
- 차량 신호, 진단 결과, AI 설명 계층 분리 원칙 문서화 완료
- `shared/contracts`에 진단/AI 요약용 데이터 계약 초안 추가
- `design-system`에 차량 진단 UI 톤과 텍스트 기준 추가

문서:
- 프로젝트 기획: [docs/project-plan.md](docs/project-plan.md)
- 권장 아키텍처: [docs/architecture.md](docs/architecture.md)
- Step 1: [docs/step1-architecture-foundation.md](docs/step1-architecture-foundation.md)
- Step 2: [docs/step2-app-shell-api-build.md](docs/step2-app-shell-api-build.md)
- Step 3: [docs/step3-design-system-and-copy.md](docs/step3-design-system-and-copy.md)
- Step 4: [docs/step4-basic-ai-summary.md](docs/step4-basic-ai-summary.md)
- Step 5: [docs/step5-ondevice-ai-evolution.md](docs/step5-ondevice-ai-evolution.md)

핵심 목표:
- `VHAL -> CarService -> CarPropertyManager -> App -> AI` 세로 관통 구조를 설명 가능한 수준으로 고정
- 결정론 진단 엔진과 확률적 AI 설명 계층을 분리
- 메뉴형 앱이 아니라 재사용 가능한 차량 결함진단 플랫폼 프레임워크로 발전
- 오프라인에서도 동작 가능한 온디바이스 AI 진단 UX로 확장

레이어 아키텍처:

```mermaid
flowchart TD
    APP["진단 앱 + 온디바이스 AI<br/>Kotlin / Java · 결함 요약 UI"]
    CPM["CarPropertyManager<br/>Car API (앱이 부르는 창구)"]
    CS["CarService<br/>CarPropertyService · 시스템 프로세스"]
    VHAL["Vehicle HAL (VHAL)<br/>벤더 프로세스 · 버스 추상화"]
    NET["차량 네트워크<br/>CAN / CAN-FD · Automotive Ethernet"]
    ECU["Gateway / MCU -> ECU<br/>TPMS · BCM · 파워트레인 ..."]

    APP --> CPM
    CPM -->|Binder · ICarProperty| CS
    CS -->|Binder · 안정 VHAL AIDL| VHAL
    VHAL --> NET
    NET --> ECU

    KERNEL["동일 Linux 커널 위 안드로이드 영역"]:::kernel
    KERNEL -. 포함 .-> APP
    KERNEL -. 포함 .-> CPM
    KERNEL -. 포함 .-> CS

    classDef kernel fill:#f8f8f8,stroke:#bdbdbd,stroke-dasharray: 5 5,color:#555;
```

핵심 해석:
- `진단 앱`, `CarPropertyManager`, `CarService`는 서로 다른 제품 계층이 아니라 같은 Linux 커널 위 안드로이드 영역에 있는 프로세스들입니다.
- 실제 차량 경계는 `Vehicle HAL` 아래부터 시작되며, 여기서 차량 네트워크와 ECU 도메인으로 연결됩니다.
- 따라서 이 프로젝트의 본질은 `앱 -> Car API -> CarService -> VHAL -> 차량 신호` 흐름을 정확히 이해하고, 그 위에 결정론 진단과 온디바이스 AI 요약을 얹는 것입니다.

현재 앱 골격:
- `Home` 화면에서 아키텍처, API, AI, 로드맵 섹션 탐색
- Fake AI 진단 1줄 요약 표시
- 향후 Step 진행 방향을 앱 안에서도 빠르게 확인 가능

실행 방법:
```powershell
cmd /c gradlew.bat :app:automotive:assembleDebug
```

다음 단계:
- Step 2 기준으로 `VehicleSignalProvider`, `DiagnosticEngine`, `AiSummaryService` 인터페이스 실제 코드화
- Step 3 기준으로 design token을 Android 리소스와 web simulator에 매핑
- Step 4 기준으로 로컬/클라우드 겸용 AI adapter seam 도입
- Step 5 기준으로 온디바이스 런타임 후보를 `MediaPipe LLM` 또는 `llama.cpp` 계열로 구체화
