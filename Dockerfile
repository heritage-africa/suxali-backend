FROM maven:3.9.12-eclipse-temurin-21-noble AS build
WORKDIR /app
COPY .mvn/ src/ mvnw pom.xml ./
RUN mvn clean package -DskipTests -P!local

FROM eclipse-temurin:21-jre-ubi9-minimal
WORKDIR /app
COPY --from=build /app/target/*.jar suxali.jar
ENTRYPOINT ["java", "-jar", "suxali.jar"]