FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Le jar est produit par l'etape "Build" du pipeline (mvn package)
COPY target/autoloc-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
