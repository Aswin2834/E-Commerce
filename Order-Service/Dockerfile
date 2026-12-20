
FROM eclipse-temurin:21-jre

# Create non-root group and user
RUN groupadd -r springgroup && \
    useradd -r -g springgroup springuser

WORKDIR /app

# Copy Spring Boot JAR
COPY target/*.jar app.jar

# Assign ownership
RUN chown springuser:springgroup /app/app.jar

# Run application as non-root user
USER springuser

EXPOSE 8083

ENTRYPOINT ["java", "-jar", "app.jar"]
