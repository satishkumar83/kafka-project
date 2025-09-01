FROM openjdk:17-jre-slim
WORKDIR /app
COPY target/service-*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
EXPOSE 80