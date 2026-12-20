
FROM eclipse-temurin:21-jre

# Create non-root group and user
RUN groupadd -r springgroup && \
    useradd -r -g springgroup springuser

WORKDIR /app

# Copy Spring Boot JAR
COPY target/*.jar app.jar

# Give ownership to non-root user
RUN chown springuser:springgroup /app/app.jar

# Switch to non-root user
USER springuser

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]
