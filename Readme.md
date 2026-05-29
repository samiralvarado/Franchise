# Franchise API - Microservicio de Gestión de Franquicias

## Sobre el Proyecto
Franchise API es una solución robusta y escalable construida con **Java 21**. Aprovecha las capacidades modernas del lenguaje para gestionar la estructura jerárquica de franquicias, sucursales y productos de manera eficiente utilizando programación reactiva con **Spring WebFlux**.

### ¿Por qué Java 21?
* **Virtual Threads (Project Loom):** Mayor escalabilidad en tareas de I/O.
* **Secured Serialization:** Mejoras de seguridad y rendimiento en el manejo de objetos.
* **Pattern Matching:** Código más limpio y legible en la lógica de negocio.

## Tecnologías Principales
* **Framework:** Spring Boot 3.3.6
* **Core:** Project Reactor (WebFlux)
* **Persistencia:** MongoDB (Driver Reactivo)
* **Calidad de Código:** Lombok, MapStruct
* **Documentación:** OpenAPI (Swagger UI)
* **Testing:** JUnit 5, Mockito, StepVerifier (Reactor Test)

## Arquitectura
El proyecto sigue principios de **Arquitectura Hexagonal (Clean Architecture)**:
1. **Domain:** Entidades de negocio, interfaces de puertos (spi) y casos de uso (usecase).
2. **Infrastructure:** Adaptadores de base de datos, mapeadores, controladores (entrypoints) y configuración.

## Requisitos Previos
* **Java 21** instalado.
* **Docker** (para la base de datos).
* **Gradle** (wrapper incluido).

## Instalación y Ejecución

### 1. Clonar el repositorio
git clone <URL_DEL_REPOSITORIO>
cd franchise-api

### 2. Levanta MongoDB usando Docker Compose
docker-compose up -d

### 3. Ejecutar la aplicacion

# Compilar y ejecutar pruebas
./gradlew build

# Correr el microservicio
./gradlew bootRun

### API Documentation
Una vez la aplicación esté corriendo, accede a:
http://localhost:8080/swagger-ui.html

### Pruebas
Ejecuta la suite de pruebas unitarias y de integración:

./gradlew test

