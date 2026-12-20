
FROM eclipse-temurin:21-jre

# Create a non-root user and group
RUN groupadd -r springgroup && \
    useradd -r -g springgroup springuser

WORKDIR /app

# Copy application JAR
COPY target/*.jar app.jar

# Give application ownership to non-root user
RUN chown -R springuser:springgroup /app

# Switch to non-root user
USER springuser

EXPOSE 8084

ENTRYPOINT ["java", "-jar", "app.jar"]
