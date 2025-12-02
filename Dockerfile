# Use an official OpenJDK 17 image as the base
FROM eclipse-temurin:17-jdk-alpine

# Set working directory inside the container
WORKDIR /app

# Copy Maven wrapper and pom.xml
COPY mvnw pom.xml ./
COPY .mvn .mvn

# Copy all source code
COPY src src

# Give execute permission to Maven wrapper
RUN chmod +x mvnw

# Build the project
RUN ./mvnw clean package -DskipTests

# Expose port (must match Spring Boot server.port)
EXPOSE 8080

# Run the jar file
CMD ["java", "-jar", "target/student_service-0.0.1-SNAPSHOT.jar"]
