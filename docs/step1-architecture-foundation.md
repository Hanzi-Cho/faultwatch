# Step 1 - Architecture Foundation

## 목표

결함진단 프로젝트의 기준 아키텍처를 VHAL 중심으로 바로잡고, 플랫폼 경계를 문서 기준으로 고정한다.

## 핵심 판단

- `CarPropertyManager`, `CarService`, 앱은 같은 안드로이드 영역에 있다
- 실제 차량 경계는 `Vehicle HAL`과 차량 네트워크다
- 진단 프로젝트의 본질은 UI가 아니라 신호 처리 경로 설계다

## 산출물

- [architecture.md](architecture.md)
- [project-plan.md](project-plan.md)

## 다음 구현 연결

이 단계가 끝나면 Step 2에서 아래를 바로 코드 구조로 연결한다.

- navigation shell
- build 파일
- API contract
- fake provider
