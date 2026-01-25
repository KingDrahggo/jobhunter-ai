# Use Maven image for build
FROM maven:3.9-eclipse-temurin-17 AS build

# Set working directory
WORKDIR /app

# Copy pom.xml and download dependencies
COPY jobhunter-api/pom.xml ./
RUN mvn dependency:go-offline

# Copy source code
COPY jobhunter-api/src ./src

# Build the application
RUN mvn clean package -DskipTests

# Use JRE for runtime
FROM eclipse-temurin:17-jre-alpine

# Set working directory
WORKDIR /app

# Copy jar from build stage
COPY --from=build /app/target/jobhunter-api-1.0.0.jar app.jar

# Expose port
EXPOSE 8080

# Run the application
CMD ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
