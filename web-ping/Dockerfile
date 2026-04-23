# Stage 1: Build Stage
# Use the official Maven image built with Eclipse Temurin JDK 25
FROM maven:3.9.14-eclipse-temurin-25 AS builder

# Set the working directory for the compilation process
WORKDIR /build

# COPY the project metadata to resolve and cache dependencies first
COPY pom.xml .

# COPY the application source code
COPY src ./src

# RUN the build to generate the executable fat JAR
RUN mvn clean package

# Stage 2: Run Stage
# Use the official lightweight Eclipse Temurin JRE 25 image for production
FROM eclipse-temurin:25-jre-jammy

# ENV sets the default ping configuration (overridable at runtime)
ENV TARGET="blog.sixeyed.com"
ENV METHOD="HEAD"
ENV INTERVAL="3000"

# Set the runtime working directory
WORKDIR /web-ping

# COPY only the final JAR from the builder stage to reduce image size
COPY --from=builder /build/target/web-ping-1.0-SNAPSHOT.jar app.jar

# CMD runs the Java application
CMD ["java", "-jar", "app.jar"]
