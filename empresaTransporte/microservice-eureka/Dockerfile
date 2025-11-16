# ===== Etapa builder =====
FROM eclipse-temurin:21 AS builder
WORKDIR /application

# Copiamos el jar generado por Maven/Gradle
COPY target/*.jar application.jar

# Extraemos las capas de Spring Boot
RUN java -Djarmode=layertools -jar application.jar extract


# ===== Etapa final =====
FROM eclipse-temurin:21
WORKDIR /app

# Copiamos las capas generadas en el builder
COPY --from=builder /application/dependencies/ ./
COPY --from=builder /application/snapshot-dependencies/ ./
COPY --from=builder /application/spring-boot-loader/ ./
COPY --from=builder /application/application/ ./

# Eureka corre en el puerto 8761 por defecto
EXPOSE 8761

ENTRYPOINT ["java", "org.springframework.boot.loader.launch.JarLauncher"]