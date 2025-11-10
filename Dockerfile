# Use Java 24 base image
FROM eclipse-temurin:24-jdk

WORKDIR /app

COPY target/Docker2-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
