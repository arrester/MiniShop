# MiniShop

사내 테스트용으로 제작된 가상의 미니 쇼핑몰 Android 앱입니다.  
Android 앱 개발 기초(Activity, SharedPreferences, SQLite 등)를 익히고, 모바일 앱 취약점 분석 실습을 함께 진행하기 위한 교육용 프로젝트입니다.

## 앱 구성

| 항목 | 내용 |
|------|------|
| 패키지 | `mobilehacking.kr.minishop` |
| 언어 | Java 11 |
| minSdk | 24 |

**화면 흐름:** LoginActivity → MainActivity → AdminActivity

- **LoginActivity** — 로그인, 사용자 정보 저장
- **MainActivity** — 잔액 조회, 일반/VIP 쿠폰 적용
- **AdminActivity** — 관리자 기능

## 빌드

```bash
./gradlew assembleDebug
```

APK 출력 경로: `app/build/outputs/apk/debug/app-debug.apk`

## 포함된 취약점 및 OWASP Mobile Top 10 (2024) 매핑

| 취약점 | 구현 위치 | OWASP 항목 |
|--------|-----------|------------|
| 하드코딩된 계정·키·쿠폰 secret | LoginActivity, MainActivity, CryptoUtil | M1 Improper Credential Usage |
| 클라이언트 단 권한 검증 | AdminActivity, SharedPreferences `role` | M3 Insecure Authentication / Authorization |
| 클라이언트 단 입력값 검증 | MainActivity 쿠폰 검증 | M4 Insufficient Input / Output Validation |
| debuggable, allowBackup, exported Activity | AndroidManifest.xml | M8 Security Misconfiguration |
| SharedPreferences·SQLite 평문/약한 보호 저장 | LoginActivity, FlagDatabaseHelper | M9 Insecure Data Storage |
| Base64, XOR 고정 키, MD5 | MainActivity, CryptoUtil, FlagDatabaseHelper | M10 Insufficient Cryptography |

## 분석 실습 도구

- **정적 분석:** jadx-gui
- **동적 분석:** adb, Android Emulator
