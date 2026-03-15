# Etapa 1: Build con Maven incluido
FROM maven:3.9.3-eclipse-temurin-17-alpine AS build

WORKDIR /app

# Copiar los archivos de Maven
COPY pom.xml .
COPY src ./src

# Compilar el proyecto y generar el jar (sin tests)
RUN mvn clean package -DskipTests

# Etapa 2: Runtime con solo JRE
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiar el jar desde la etapa build
COPY --from=build /app/target/*.jar app.jar

# Exponer el puerto de Spring Boot
EXPOSE 8080

# Ejecutar la aplicación
ENTRYPOINT ["java","-jar","app.jar"]
