FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 9095
ENTRYPOINT ["java","-jar","/app/app.jar"]
