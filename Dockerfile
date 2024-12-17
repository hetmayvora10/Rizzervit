FROM maven:3.9.9-eclipse-temurin-23-noble AS build
COPY . .
RUN mvn clean package -DskipTests

FROM maven:3.9.9-eclipse-temurin-23-noble
COPY --from=build /target/cinepass-0.0.1-SNAPSHOT.jar cinepass.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","cinepass.jar"]
