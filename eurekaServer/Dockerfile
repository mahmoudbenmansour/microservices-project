FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target/eurekaServer-0.0.1-SNAPSHOT.jar appEureka.jar
EXPOSE 8761
ENTRYPOINT ["java","-jar","appEureka.jar"]

