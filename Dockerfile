
# Build stage
FROM maven:3.10.2-eclipse-temurin-25-noble AS build

WORKDIR /app

COPY . .

RUN mvn -B -s .mvn/settings.xml -DskipTests clean package

# Run stage
FROM eclipse-temurin:25-jre-noble

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
