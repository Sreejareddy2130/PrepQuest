# Build stage
FROM maven:3.9-eclipse-temurin-21 as builder

WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copy the JAR from builder stage
COPY --from=builder /app/target/prepquest-0.0.1-SNAPSHOT.jar app.jar

# Copy application properties
COPY src/main/resources/application.properties ./

# Expose port
EXPOSE 8080

# Set environment variable
ENV JWT_SECRET=${JWT_SECRET:-YW5kZXNpZ25lZGZvcnRoZXN0YXJ0dXBwcmVxdWVzdGFwcGxpY2F0aW9ud2l0aGp3dHRva2VuZ2VuZXJhdGlvbmFuZGF1dGhlbnRpY2F0aW9u}

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
