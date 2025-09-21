# ===== Stage 1: build con Gradle ====
FROM gradle:8.10.0-jdk17 AS builder
WORKDIR /app
COPY . .
RUN gradle clean bootJar --no-daemon

# ===== Stage 2: run con JRE ===
FROM eclipse-temurin:17-jre
WORKDIR /app
# El jar final termina en -1.jar porque version = '1' en build.gradle
COPY --from=builder /app/build/libs/*-1.jar /app/app.jar
EXPOSE 8080
ENV PORT=8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
