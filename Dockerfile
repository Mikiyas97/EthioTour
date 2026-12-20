# Stage 1: Build React/Vite frontend bundle
FROM node:20-alpine AS frontend-build
WORKDIR /frontend

COPY frontend/package.json frontend/package-lock.json ./
RUN npm ci

COPY frontend/ ./
RUN npm run build

# Stage 2: Build Spring Boot backend with bundled frontend static assets
FROM eclipse-temurin:21-jdk-alpine AS backend-build
WORKDIR /workspace

COPY backend/.mvn/ .mvn/
COPY backend/mvnw backend/pom.xml ./
COPY backend/domain/pom.xml domain/
COPY backend/service/pom.xml service/
COPY backend/repository/pom.xml repository/
COPY backend/controller/pom.xml controller/

RUN chmod +x mvnw && sed -i 's/\r$//' mvnw && ./mvnw -B -pl controller -am dependency:go-offline -DexcludeGroupIds=com.ethiotour

COPY backend/domain/src domain/src
COPY backend/service/src service/src
COPY backend/repository/src repository/src
COPY backend/controller/src controller/src
COPY --from=frontend-build /frontend/dist controller/src/main/resources/static/

RUN ./mvnw -B -pl controller -am package -DskipTests

# Stage 3: Minimal JRE runtime serving both SPA and API on $PORT
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=backend-build /workspace/controller/target/controller-*.jar /app/app.jar

ENV SPRING_PROFILES_ACTIVE=prod

EXPOSE 8080

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "/app/app.jar"]
