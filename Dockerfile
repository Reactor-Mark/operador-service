# Usamos JDK 17
FROM eclipse-temurin:17-jdk-alpine

# Directorio de trabajo
WORKDIR /app

# Copiamos el JAR ya construido
COPY operador-service-0.0.1-SNAPSHOT.jar app.jar

# Puerto que expone el servicio
EXPOSE 8081

# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]
