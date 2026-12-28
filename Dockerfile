FROM eclipse-temurin:21-jre
COPY target/webapp.jar /app.jar
EXPOSE 8080
CMD ["java", "-jar", "/app.jar"]
