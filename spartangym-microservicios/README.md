# SpartanGym Microservicios

Sistema backend distribuido para la gestion de un gimnasio. El proyecto esta construido con Java 21, Spring Boot, Spring Cloud, MySQL, Docker, Eureka, API Gateway, Swagger/OpenAPI, JUnit y Mockito.

## Autor

Nicolas Vega

## Descripcion general

SpartanGym esta organizado como una arquitectura de microservicios. Cada microservicio resuelve una parte del negocio y expone endpoints REST. El acceso externo se centraliza mediante `api-gateway`, mientras que `eureka-server` permite registrar y descubrir servicios por nombre.

El proyecto puede ejecutarse de dos formas:

- Con Docker Compose y MySQL, recomendado para la entrega.
- En modo local con H2, util si Docker no esta disponible en el computador.

## Arquitectura

```text
Cliente / Swagger / Postman
        |
        v
API Gateway :8090
        |
        v
Eureka Server :8761
        |
        v
Microservicios :8080 - :8089
        |
        v
MySQL :3306 o H2 en modo local
```

## Microservicios

| Servicio | Puerto | Responsabilidad | Base de datos |
|---|---:|---|---|
| `eureka-server` | 8761 | Registro y descubrimiento de servicios | No usa |
| `api-gateway` | 8090 | Entrada central, rutas y Swagger centralizado | No usa |
| `autentificacion` | 8080 | Usuarios, login y roles | `db_spartangym_auth` |
| `clase` | 8081 | Clases, horarios y disponibilidad | `db_spartangym_clase` |
| `inventario` | 8082 | Productos, equipos y mantenciones | `db_spartangym_inventario` |
| `finanzas` | 8083 | Pagos, deudas y boletas | `db_spartangym_finanzas` |
| `planes` | 8084 | Planes y membresias | `db_spartangym_planes` |
| `rutinas` | 8085 | Rutinas, ejercicios y asignaciones | `db_spartangym_rutinas` |
| `asistencia` | 8086 | Check-in, check-out y consultas de asistencia | `db_spartangym_asistencia` |
| `reservas` | 8087 | Reservas de clases | `db_spartangym_reservas` |
| `notificaciones` | 8088 | Creacion y consulta de notificaciones | `db_spartangym_notificaciones` |
| `resenas` | 8089 | Resenas de usuarios sobre clases | `db_spartangym_resenas` |

## Estructura por microservicio

Cada microservicio de negocio sigue el patron CSR:

- `controller`: expone endpoints REST y codigos HTTP.
- `service`: contiene reglas de negocio, validaciones y comunicacion remota.
- `repository`: acceso a datos con Spring Data JPA.
- `model`: entidades JPA y relaciones internas del servicio.
- `dto`: objetos de entrada y salida.
- `exception`: manejo controlado de errores.
- `config`: datos iniciales y configuraciones del servicio.

## Comunicacion entre microservicios

La comunicacion interna usa Spring Cloud OpenFeign y Eureka. Los servicios no dependen de puertos fijos, sino de nombres registrados:

```java
@FeignClient(name = "spartan-planes")
public interface PlanesClient {

    @GetMapping("/api/v1/membresias/usuario/{usuarioId}/vigente")
    MembresiaVigenteDTO buscarMembresiaVigente(@PathVariable Integer usuarioId);
}
```

Flujos principales:

| Origen | Destino | Motivo |
|---|---|---|
| `asistencia` | `planes` | Validar membresia vigente |
| `asistencia` | `reservas` | Validar reservas asociadas |
| `reservas` | `planes` | Validar membresia antes de reservar |
| `reservas` | `clase` | Consultar disponibilidad de clase |
| `reservas` | `notificaciones` | Crear aviso de reserva |
| `finanzas` | `planes` | Consultar plan y crear membresia |
| `finanzas` | `notificaciones` | Notificar pagos |
| `rutinas` | `autentificacion` | Validar usuario/rol |
| `rutinas` | `notificaciones` | Notificar asignacion de rutina |
| `resenas` | `autentificacion` | Validar usuario |
| `resenas` | `clase` | Validar clase evaluada |

Las llamadas Feign tienen tiempos de espera configurados para evitar que un servicio quede bloqueado si otro no responde.

## Relaciones de datos

Cada microservicio mantiene su propio modelo de datos. Las relaciones internas usan JPA:

- `clase`: `HorarioClase` pertenece a `Clase`.
- `inventario`: `Mantencion` pertenece a `Equipo`.
- `planes`: `Membresia` pertenece a `Plan`.
- `finanzas`: `Boleta` pertenece a `Pago`.
- `rutinas`: `RutinaEjercicio` relaciona `Rutina` y `Ejercicio`; `AsignacionRutina` pertenece a `Rutina`.

Entre microservicios se guardan identificadores simples, por ejemplo `usuarioId`, `claseId` o `planId`. Esto mantiene separados los limites de cada servicio.

## Eureka

Eureka se abre en:

```text
http://localhost:8761
```

Cada servicio se registra con `spring.application.name`:

```yaml
spring:
  application:
    name: spartan-planes

eureka:
  client:
    service-url:
      defaultZone: ${EUREKA_URL:http://localhost:8761/eureka/}
```

## API Gateway

El Gateway corre en:

```text
http://localhost:8090
```

Ejemplo de ruta:

```yaml
- id: planes
  uri: lb://spartan-planes
  predicates:
    - Path=/api/v1/planes/**,/api/v1/membresias/**
```

`lb://` indica que el Gateway busca el servicio en Eureka y redirige la solicitud hacia la instancia disponible.

## Swagger / OpenAPI

Swagger centralizado:

```text
http://localhost:8090/swagger-ui.html
```

Documentacion OpenAPI por Gateway:

| Servicio | URL |
|---|---|
| autentificacion | `http://localhost:8090/openapi/autentificacion` |
| clase | `http://localhost:8090/openapi/clase` |
| inventario | `http://localhost:8090/openapi/inventario` |
| finanzas | `http://localhost:8090/openapi/finanzas` |
| planes | `http://localhost:8090/openapi/planes` |
| rutinas | `http://localhost:8090/openapi/rutinas` |
| asistencia | `http://localhost:8090/openapi/asistencia` |
| reservas | `http://localhost:8090/openapi/reservas` |
| notificaciones | `http://localhost:8090/openapi/notificaciones` |
| resenas | `http://localhost:8090/openapi/resenas` |

Tambien se puede abrir Swagger directo por microservicio:

```text
http://localhost:8084/swagger-ui/index.html
http://localhost:8084/v3/api-docs
```

Se debe cambiar `8084` por el puerto del microservicio que se quiera revisar.

## Ejecucion recomendada

Desde la carpeta del proyecto:

```powershell
.\start-spartangym.cmd
```

El script intenta levantar primero con Docker Compose. Si Docker no esta disponible, usa el modo local con H2.

Verificar que todo responde:

```powershell
.\verify-spartangym.cmd
```

Detener servicios:

```powershell
.\stop-spartangym.cmd
```

El script de inicio revisa si los puertos del proyecto estan ocupados. Si hay conflicto, muestra que proceso esta usando el puerto para poder cerrarlo manualmente sin detener procesos ajenos.

## Versiones de ejecucion

La ejecucion principal es con Docker. Las versiones usadas por los contenedores quedan fijadas en `.env`:

```text
MAVEN_IMAGE=maven:3.9.9-eclipse-temurin-21
JAVA_RUNTIME_IMAGE=eclipse-temurin:21-jre
MYSQL_IMAGE=mysql:8.4
```

Con Docker no es necesario instalar Java, Maven ni MySQL en el computador, porque esas versiones se descargan como imagenes. Para modo local si se requiere JDK 21 y Maven instalados.

## Ejecucion con Docker Compose

Levantar todo:

```powershell
docker compose up --build -d
```

Ver estado:

```powershell
docker compose ps
```

Ver logs del Gateway:

```powershell
docker compose logs --tail 80 api-gateway
```

Detener:

```powershell
docker compose down
```

## Ejecucion local sin Docker

Requisitos:

- JDK 21
- Maven

No requiere MySQL si se usa el perfil `local`, porque cada microservicio utiliza H2 en memoria.

Ejecutar:

```powershell
.\scripts\start-spartangym.ps1 -Local
```

Detener:

```powershell
.\scripts\stop-all.ps1
```

## Pruebas

Ejecutar pruebas de un microservicio:

```powershell
cd planes
mvn test
```

Ejecutar pruebas de todos los microservicios de negocio:

```powershell
$services = @('autentificacion','clase','inventario','finanzas','planes','rutinas','asistencia','reservas','notificaciones','resenas')
foreach ($s in $services) {
  Push-Location $s
  mvn test
  Pop-Location
}
```

La capa `service` tiene pruebas unitarias con JUnit y Mockito para reglas de negocio, casos correctos, errores esperados y comunicacion remota simulada.

Cobertura de la capa `service` medida como evidencia interna:

| Servicio | Cobertura lineal de `service` |
|---|---:|
| autentificacion | 94.44% |
| clase | 96.18% |
| inventario | 98.46% |
| finanzas | 94.94% |
| planes | 96.10% |
| rutinas | 93.93% |
| asistencia | 91.57% |
| reservas | 92.39% |
| notificaciones | 100.00% |
| resenas | 84.76% |

## Endpoints principales

| Area | Endpoint base |
|---|---|
| Auth | `/api/v1/auth` |
| Usuarios | `/api/v1/usuarios` |
| Clases | `/api/v1/clases` |
| Productos | `/api/v1/productos` |
| Equipos | `/api/v1/equipos` |
| Pagos | `/api/v1/pagos` |
| Boletas | `/api/v1/boletas` |
| Deudas | `/api/v1/deudas` |
| Planes | `/api/v1/planes` |
| Membresias | `/api/v1/membresias` |
| Rutinas | `/api/v1/rutinas` |
| Ejercicios | `/api/v1/ejercicios` |
| Asistencias | `/api/v1/asistencias` |
| Reservas | `/api/v1/reservas` |
| Notificaciones | `/api/v1/notificaciones` |
| Resenas | `/api/v1/resenas` |

## Evidencia sugerida para la defensa

- Captura de `docker compose ps`.
- Captura de Eureka con servicios registrados.
- Captura de Swagger centralizado.
- Captura de un endpoint probado desde Swagger o Postman.
- Captura de `mvn test` pasando.
- Captura del historial de commits.
- Enlace del repositorio GitHub.

## Repositorio

```text
https://github.com/Nicricht/spartangym-microservicios
```

Rama preparada:

```text
proyecto-final-entrega
```
