FROM eclipse-temurin:17-jdk

COPY target/HRpmsystem.jar HRpmsdocker.jar

EXPOSE 8080

ENTRYPOINT [ "java","-jar","HRpmsdocker.jar"]