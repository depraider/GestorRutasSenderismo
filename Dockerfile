# 1. Fase de Compilación (Build Stage)
# Usamos una imagen que tiene Java y Maven preinstalados para compilar el código.
FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia el archivo pom.xml para descargar dependencias primero (aprovecha el cache de Docker)
COPY pom.xml .

# Descarga las dependencias
RUN mvn dependency:go-offline

# Copia todo el código fuente del proyecto
COPY src /app/src

# Compila y empaqueta la aplicación en un archivo .jar (Salta los tests por rapidez)
RUN mvn clean install -DskipTests

# 2. Fase de Ejecución (Run Stage)
# Usamos una imagen más ligera (solo Java Runtime Environment) para el despliegue
FROM eclipse-temurin:17-jre-alpine

# Expone el puerto por defecto de Spring Boot (8080)
EXPOSE 8080

# Copia el archivo .jar compilado desde la Fase de Compilación
COPY --from=builder /app/target/*.jar app.jar

# Comando para ejecutar la aplicación cuando se inicia el contenedor
ENTRYPOINT ["java", "-jar", "app.jar"]
