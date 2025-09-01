# Use a Java 11 base image
FROM openjdk:21-slim AS builder

MAINTAINER jllano "jllano@favorita.com"

# Copy the executable JAR from the build directory to the container
COPY build/libs/wp-root-services-1.0.0-SNAPSHOT.jar /app/app.jar

# Sets the working directory inside the container
WORKDIR /app

# Command to run Spring Boot application when container starts
CMD ["java", "-jar", "app.jar"]
