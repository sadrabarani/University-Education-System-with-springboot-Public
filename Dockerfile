FROM openjdk:21-jdk-slim
COPY target/*.jar myproject.jar
ENTRYPOINT ["java","-jar","/myproject.jar"]