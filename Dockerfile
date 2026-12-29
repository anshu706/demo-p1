FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY build/hello-java.jar app.jar
EXPOSE 8000
CMD ["java", "-jar", "app.jar"]
