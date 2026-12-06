# Stage 1: Build
FROM maven:3.9.12-eclipse-temurin-21 AS build

WORKDIR /app

COPY application/pom.xml .
COPY application/src ./src

RUN mvn clean package -DskipTests

# Stage 2: Runtime
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/welcome-home-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
