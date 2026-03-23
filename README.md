# invex-prueba-daniel-hex

Servicio REST para gestión de empleados — Prueba técnica desarrollada con arquitectura hexagonal.

## Stack

- Java 17 + Spring Boot 2.7.18
- Spring Data JPA + Hibernate
- MySQL (producción) / H2 (pruebas)
- MapStruct + Lombok
- Springdoc OpenAPI (Swagger)
- JUnit 5 + Mockito

## Requisitos previos

- JDK 17
- Maven 3.8+
- MySQL 8 corriendo en `localhost:3306`

## Configuración

Edita `src/main/resources/application.yml` con tus credenciales de MySQL:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/invex_employees?...
    username: <tu_usuario>
    password: <tu_password>
```

Crea la base de datos antes de arrancar:

```sql
CREATE DATABASE invex_employees CHARACTER SET utf8mb4;
```

## Ejecución

```bash
# Instalar dependencias y compilar
mvn clean install -DskipTests

# Arrancar el servidor
mvn spring-boot:run
```

El servidor inicia en `http://localhost:8080`

## Documentación Swagger

Una vez arrancado, abre en el navegador:

```
http://localhost:8080/swagger-ui.html
```

## Pruebas unitarias

```bash
mvn test
```

Las pruebas usan H2 en memoria; no requieren MySQL.

## Endpoints principales

| Método | URL                           | Descripción                 |
| ------ | ----------------------------- | --------------------------- |
| GET    | `/employees`                  | Lista todos los empleados   |
| GET    | `/employees/{id}`             | Detalle de un empleado      |
| POST   | `/employees`                  | Crea uno o varios empleados |
| PUT    | `/employees/{id}`             | Actualiza un empleado       |
| DELETE | `/employees/{id}`             | Elimina un empleado         |
| GET    | `/employees/search?name=Juan` | Busca por nombre            |

## Health check

```
http://localhost:8080/actuator/health
```

## Estructura del proyecto (Arquitectura Hexagonal)

```
src/main/java/com/invex/employees/
├── domain/model/          # Modelo de negocio puro
├── application/
│   ├── port/in/           # Contratos de entrada (casos de uso)
│   ├── port/out/          # Contratos de salida (repositorios)
│   └── service/           # Implementación de los casos de uso
└── infrastructure/
    ├── adapter/in/rest/   # Controladores REST + DTOs
    ├── adapter/out/       # Adaptador JPA (base de datos)
    ├── config/            # Configuración Swagger
    ├── exception/         # Manejo de errores
    └── mapper/            # Conversión entre capas
```
