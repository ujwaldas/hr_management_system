# Build Stage
FROM maven:3.9.5-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom.xml first for better caching
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Run Stage
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Copy the built jar (using exact filename)
COPY --from=build /app/target/hr-system-1.0.0.jar app.jar

# Create non-root user
RUN groupadd -r hruser && useradd -r -g hruser hruser
RUN chown hruser:hruser app.jar
USER hruser

EXPOSE 8080

# Simple health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
  CMD wget --no-verbose --tries=1 --spider http://localhost:8080/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]
