FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /workspace

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY domain/pom.xml domain/
COPY service/pom.xml service/
COPY repository/pom.xml repository/
COPY controller/pom.xml controller/

RUN chmod +x mvnw && sed -i 's/\r$//' mvnw && ./mvnw -B -pl controller -am dependency:go-offline -DexcludeGroupIds=com.ethiotour

COPY domain/src domain/src
COPY service/src service/src
COPY repository/src repository/src
COPY controller/src controller/src

RUN ./mvnw -B -pl controller -am package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /workspace/controller/target/controller-*.jar /app/app.jar
COPY uploads/images /app/seed-images

ENV SPRING_PROFILES_ACTIVE=prod \
    UPLOAD_DIR=/app/uploads/images

EXPOSE 8080

ENTRYPOINT ["/bin/sh", "-c", "mkdir -p \"$UPLOAD_DIR\" && cd /app/seed-images && find . -type d -exec mkdir -p \"$UPLOAD_DIR/{}\" \\; && find . -type f -exec sh -c 'for f; do [ -e \"$UPLOAD_DIR/$f\" ] || cp \"$f\" \"$UPLOAD_DIR/$f\"; done' _ {} + && cd /app && exec java -XX:MaxRAMPercentage=75.0 -jar /app/app.jar"]
