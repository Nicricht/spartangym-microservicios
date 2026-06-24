# SpartanGym

Sistema de gestion de gimnasio desarrollado con arquitectura de microservicios usando Spring Boot.

## Microservicios

- spartan-auth
- spartan-clase
- spartan-inventario
- spartan-finanzas
- spartan-planes
- spartan-rutinas
- spartan-asistencia
- spartan-reservas
- spartan-notificaciones
- spartan-resenas
- spartan-eureka-server
- spartan-api-gateway

## Tecnologias

- Java 21
- Spring Boot 3.5.15
- Spring Data JPA
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Cloud OpenFeign
- JUnit 5 / Mockito
- Swagger / OpenAPI
- MySQL
- Docker
- Docker Compose
- Maven
- Postman
- GitHub

## Descripcion

El sistema permite gestionar usuarios, autenticacion, planes, membresias, clases, reservas, pagos, asistencia, rutinas, inventario, resenas y notificaciones.

Cada microservicio tiene su propia responsabilidad y su propia base de datos.

## Puertos

- spartan-auth: 8080
- spartan-clase: 8081
- spartan-inventario: 8082
- spartan-finanzas: 8083
- spartan-planes: 8084
- spartan-rutinas: 8085
- spartan-asistencia: 8086
- spartan-reservas: 8087
- spartan-notificaciones: 8088
- spartan-resenas: 8089
- spartan-api-gateway: 8090
- spartan-eureka-server: 8761

## Eureka y Gateway

Eureka permite que los microservicios se registren y se descubran por nombre.

- Panel Eureka: http://localhost:8761

El API Gateway es la entrada central al sistema:

- Gateway: http://localhost:8090

Ejemplos usando Gateway:

- http://localhost:8090/api/v1/usuarios
- http://localhost:8090/api/v1/planes
- http://localhost:8090/api/v1/reservas
- http://localhost:8090/api/v1/notificaciones

## Swagger / OpenAPI

Cada microservicio expone documentacion interactiva con Swagger UI:

- spartan-auth: http://localhost:8080/swagger-ui.html
- spartan-clase: http://localhost:8081/swagger-ui.html
- spartan-inventario: http://localhost:8082/swagger-ui.html
- spartan-finanzas: http://localhost:8083/swagger-ui.html
- spartan-planes: http://localhost:8084/swagger-ui.html
- spartan-rutinas: http://localhost:8085/swagger-ui.html
- spartan-asistencia: http://localhost:8086/swagger-ui.html
- spartan-reservas: http://localhost:8087/swagger-ui.html
- spartan-notificaciones: http://localhost:8088/swagger-ui.html
- spartan-resenas: http://localhost:8089/swagger-ui.html

La especificacion OpenAPI en JSON esta disponible en:

- http://localhost:{puerto}/v3/api-docs

El Gateway tambien muestra una vista Swagger centralizada:

- http://localhost:8090/swagger-ui.html

## Orden recomendado de ejecucion

1. Activar MySQL.
2. Crear las bases de datos con `scripts/create-databases.sql`.
3. Ejecutar `scripts/run-all.ps1`.
4. Esperar que Eureka muestre los servicios registrados.
5. Probar endpoints en Swagger o Postman.

Para detener los servicios del proyecto:

- `scripts/stop-all.ps1`

## Ejecucion con Docker

Docker permite levantar todo el sistema sin depender de Laragon ni de ejecutar cada servicio manualmente.

Requisitos:

- Docker Desktop iniciado.
- Puerto 3306 libre si no se usa Laragon al mismo tiempo.
- Puertos 8080 a 8090 y 8761 libres.

Comandos:

```powershell
docker compose up --build
```

Para ejecutar en segundo plano:

```powershell
docker compose up --build -d
```

Para detener los contenedores:

```powershell
docker compose down
```

Para borrar tambien el volumen de MySQL y reiniciar las bases de datos:

```powershell
docker compose down -v
```

URLs principales con Docker:

- Eureka: http://localhost:8761
- Gateway: http://localhost:8090
- Swagger Gateway: http://localhost:8090/swagger-ui.html

## Seguridad

El sistema considera autenticacion, roles de usuario, encriptacion de contrasenas y generacion de token.
