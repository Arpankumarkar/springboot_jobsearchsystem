# Use Java 17 base image
FROM eclipse-temurin:17-jdk-alpine

# Create a volume for temporary files
VOLUME /tmp

# Copy the built JAR file into the container
COPY target/eureka-server-0.0.1-SNAPSHOT.jar app.jar

# Run the application
ENTRYPOINT ["java", "-jar", "/app.jar"]
