# syntax=docker/dockerfile:1
# Shared image definition for every Spring Boot module.
# Usage: docker build --build-arg SERVICE=<module-dir> .

FROM eclipse-temurin:17-jdk AS build
ARG SERVICE
WORKDIR /workspace
COPY ${SERVICE}/ .
RUN --mount=type=cache,target=/root/.gradle,sharing=locked \
    chmod +x gradlew && ./gradlew --no-daemon bootJar -x test

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /workspace/build/libs/*-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
