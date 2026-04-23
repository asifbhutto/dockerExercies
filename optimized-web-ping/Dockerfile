# Stage 1: Build (Maven and JDK included here only)
FROM maven:3.9.14-eclipse-temurin-25 AS builder
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package

# Stage 2: Final Image (Reuse the base image layers)
# This image contains the slim OS and Java runtime
FROM web-ping-base

# Only the application layer is added here
COPY --from=builder /build/target/optimized-web-ping-1.0-SNAPSHOT.jar .

# Default command to run the application
CMD ["java", "-jar", "app.jar"]
