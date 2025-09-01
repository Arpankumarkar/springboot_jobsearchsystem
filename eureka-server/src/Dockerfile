FROM eclipse-temurin:8-jdk-alpine
VOLUME /tmp
COPY target/eureka-server-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["/bin/sh","C","java -jar /app.jar"]