# 🗓️ Reservation System

예약 및 결제 기능을 포함한 백엔드 API 서버

## 🛠️ 기술 스택
- kotlin
- Spring Boot 3.2
- MyBatis
- PostgreSQL
- JWT
- Docker

## 📦 실행 방법

### 1. 환경 설정
```bash
cp src/main/resources/application.yml.example src/main/resources/application.yml
```
application.yml 열어서 비밀번호 등 설정 변경

### 2. PostgreSQL 실행
```bash
docker-compose up -d
```

### 3. 서버 실행
```bash
./gradlew bootRun
```

## 📁 프로젝트 구조
```
src/main/kotlin/com/kms/reservation/
├── controller/
├── service/
├── mapper/
├── domain/
├── dto/
├── config/
└── util/
```
## 📌 주요 기능
- 회원가입 / 로그인 (JWT 인증)
- 예약 생성 / 조회 / 취소
- 결제 처리
- 환불 처리