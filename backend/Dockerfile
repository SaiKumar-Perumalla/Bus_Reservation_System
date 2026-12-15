# Build the Spring Boot backend with the Gradle wrapper (Java 17).
FROM eclipse-temurin:17-jdk-jammy AS build
WORKDIR /app
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
COPY src ./src
RUN chmod +x gradlew && ./gradlew bootJar --no-daemon -x test && JAR=$(ls build/libs/*.jar | grep -v plain | head -n 1) && cp "$JAR" /app/app.jar

# Run only the built jar on a Java 17 runtime.
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /app/app.jar app.jar
# Render provides PORT at runtime; application.properties maps it to server.port.
ENV PORT=8080
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
