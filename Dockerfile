# ETAPA 1: Compilación (Build)
# Usamos una imagen de Gradle con JDK 21 para compilar el proyecto
FROM gradle:8.5-jdk21 AS build

# Copiamos todo el código fuente al contenedor
COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src

# Ejecutamos el build ignorando los tests para acelerar el empaquetado (opcional)
RUN gradle build --no-daemon -x test

# ETAPA 2: Ejecución (Run)
# Usamos una imagen de JRE más ligera para ejecutar la aplicación
FROM eclipse-temurin:21-jre-jammy

# Creamos un usuario para no ejecutar la app como root (seguridad)
RUN addgroup --system spring && adduser --system --group spring
USER spring:spring

# Copiamos el JAR generado desde la etapa de compilación
COPY --from=build /home/gradle/src/build/libs/*.jar app.jar

# Exponemos el puerto de la aplicación
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "/app.jar"]