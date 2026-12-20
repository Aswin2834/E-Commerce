
FROM eclipse-temurin:21-jre

# Create non-root group and user
RUN groupadd -r springgroup && \
    useradd -r -g springgroup springuser

WORKDIR /app

# Copy Spring Boot application JAR
COPY target/*.jar app.jar

# Assign ownership to non-root user
RUN chown springuser:springgroup /app/app.jar

# Run application as non-root user
USER springuser

EXPOSE 8086

ENTRYPOINT ["java", "-jar", "app.jar"]
