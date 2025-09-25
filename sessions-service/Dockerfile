# ---- build stage ----
FROM gradle:8.4-jdk17 AS builder
WORKDIR /workspace
COPY . .
RUN gradle clean build -x test

# ---- runtime stage ----
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /workspace/build/libs/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]
