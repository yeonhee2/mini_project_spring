# ---------- Build stage ----------
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Gradle wrapper & build files 먼저 복사 (캐시 최적화)
COPY gradlew ./
COPY gradle ./gradle
COPY build.gradle settings.gradle ./

# 소스 복사
COPY src ./src

# 실행 권한 부여 + 빌드 (테스트는 배포 안정 위해 스킵)
RUN chmod +x ./gradlew
RUN ./gradlew clean bootJar -x test

# ---------- Run stage ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# 빌드된 jar 복사
COPY --from=build /app/build/libs/*.jar app.jar

# Render는 PORT 환경변수를 제공함 (스프링은 server.port=${PORT:8888}로 이미 대응)
EXPOSE 8080

# 실행
ENTRYPOINT ["java","-jar","/app/app.jar"]

