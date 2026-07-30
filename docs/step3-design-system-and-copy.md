# Step 3 - Design System And Copy

## 목표

차량용 진단 UI가 너무 엔지니어링 콘솔처럼 보이지 않게 하면서도, 운전 중 읽기 쉬운 정보 구조를 고정한다.

## 기본 원칙

- 경고색은 정말 위험할 때만 사용
- 정상 상태는 차분한 neutral + teal 중심
- 운전자 문구는 짧고 단정하게 유지
- 정비용 상세는 별도 화면 계층으로 분리

## 필수 컴포넌트

- status chip
- diagnostic card
- confidence row
- recommended action banner
- AI summary line

## 텍스트 예시

- `Front-left tire pressure is dropping faster than expected.`
- `Low temperature alone does not explain this change.`
- `Drive carefully and inspect soon.`

## 다음 단계 연결

Step 4에서 위 텍스트를 fake AI summary로 먼저 출력한다.
