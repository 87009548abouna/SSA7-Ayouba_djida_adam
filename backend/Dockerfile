FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/backend-1.0.0.jar app.jar

EXPOSE 8081

USER 10001:10001

ENTRYPOINT ["java", "-jar", "app.jar"]
