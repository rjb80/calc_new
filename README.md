# 계산기 (BasicCalculator)

안드로이드 기본 계산기 앱 (Java).

## 기능
- 사칙연산: + − × ÷
- C(전체 초기화), +/−(부호 전환), %(백분율)
- 소수점 입력, 연속 계산(체이닝), 0으로 나누기 시 "오류" 표시

## 실행 방법
1. Android Studio 실행 → **Open** → 이 `BasicCalculator` 폴더 선택
2. Gradle 동기화가 끝나면 상단 ▶(Run) 클릭
3. 에뮬레이터 또는 실제 기기에서 실행

- 언어: Java / minSdk 21 / targetSdk 34
- 패키지: `com.example.calculator`

## 주요 파일
- `app/src/main/java/com/example/calculator/MainActivity.java` — 계산 로직
- `app/src/main/res/layout/activity_main.xml` — 화면 레이아웃
- `app/src/main/res/values/` — 색상/문자열/스타일 리소스

## GitHub 자동 빌드로 APK 받기
1. GitHub에서 새 저장소(repository)를 만든다. (Public/Private 무관)
2. 이 폴더의 파일 전체를 저장소에 올린다. (드래그 앤 드롭 업로드 또는 git push)
   - 반드시 `.github/workflows/build.yml` 경로가 그대로 유지되어야 한다.
3. 업로드가 끝나면 저장소 상단 **Actions** 탭으로 이동한다.
4. "Build APK" 워크플로가 자동 실행된다. (약 3~5분 소요)
5. 실행이 끝나면(초록 체크) 해당 실행을 클릭 → 맨 아래 **Artifacts**의
   `BasicCalculator-debug-apk` 를 다운로드한다.
6. 압축을 풀면 `app-debug.apk` 가 있다. 이 파일을 휴대폰으로 보내 설치한다.
   - 설치 시 "출처를 알 수 없는 앱" 허용이 필요할 수 있다. (디버그 서명 APK)
