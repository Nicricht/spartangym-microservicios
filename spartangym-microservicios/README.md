# SpartanGym Microservicios

Sistema backend distribuido para la gestion de un gimnasio, construido con Java 21, Spring Boot, Spring Cloud, MySQL, Docker, Eureka, API Gateway, Swagger/OpenAPI, JUnit y Mockito.

## Integrantes

Nicolás Vega

## Descripcion General

SpartanGym esta organizado como una arquitectura de microservicios. Cada servicio resuelve una responsabilidad del negocio y expone endpoints REST. El acceso externo se centraliza mediante `api-gateway`, mientras que `eureka-server` permite registrar y descubrir los microservicios por nombre.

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
MySQL :3306
```

## Microservicios

| Servicio | Puerto | Responsabilidad | Base de datos |
|---|---:|---|---|
| `eureka-server` | 8761 | Registro y descubrimiento de servicios | No usa |
| `api-gateway` | 8090 | Entrada central, rutas y Swagger centralizado | No usa |
| `autentificacion` | 8080 | Usuarios, autenticacion y roles | `db_spartangym_auth` |
| `clase` | 8081 | Clases, horarios y disponibilidad | `db_spartangym_clase` |
| `inventario` | 8082 | Productos, equipos y mantenciones | `db_spartangym_inventario` |
| `finanzas` | 8083 | Pagos, deudas y boletas | `db_spartangym_finanzas` |
| `planes` | 8084 | Planes y membresias | `db_spartangym_planes` |
| `rutinas` | 8085 | Rutinas, ejercicios y asignaciones | `db_spartangym_rutinas` |
| `asistencia` | 8086 | Check-in, check-out y consultas de asistencia | `db_spartangym_asistencia` |
| `reservas` | 8087 | Reservas de clases | `db_spartangym_reservas` |
| `notificaciones` | 8088 | Creacion y consulta de notificaciones | `db_spartangym_notificaciones` |
| `resenas` | 8089 | Resenas de usuarios sobre clases | `db_spartangym_resenas` |

## Patron CSR

Cada microservicio de negocio mantiene una estructura explicable:

- `controller`: expone endpoints REST.
- `service`: contiene reglas de negocio y validaciones funcionales.
- `repository`: acceso a datos con Spring Data JPA.
- `model`: entidades JPA.
- `dto`: objetos para entrada y salida de datos.
- `exception`: manejo controlado de errores.

## Comunicacion REST Entre Microservicios

La comunicacion interna usa Spring Cloud OpenFeign y Eureka. En vez de llamar a puertos fijos como `localhost:8084`, los servicios llaman por nombre registrado:

```java
@FeignClient(name = "spartan-planes")
public interface PlanesClient {

    @GetMapping("/api/v1/membresias/usuario/{usuarioId}/vigente")
    MembresiaVigenteDTO buscarMembresiaVigente(@PathVariable Integer usuarioId);
}
```

Ejemplos de comunicacion:

| Origen | Destino | Motivo |
|---|---|---|
| `asistencia` | `planes` | Validar membresia vigente |
| `asistencia` | `reservas` | Validar reservas asociadas |
| `reservas` | `planes` | Validar membresia antes de reservar |
| `reservas` | `clase` | Consultar disponibilidad de clase |
| `reservas` | `notificaciones` | Crear aviso al reservar |
| `finanzas` | `planes` | Consultar plan/membresia |
| `finanzas` | `notificaciones` | Notificar pagos o deuda |
| `rutinas` | `autentificacion` | Validar usuario |
| `rutinas` | `notificaciones` | Notificar asignacion |
| `resenas` | `autentificacion` | Validar usuario |
| `resenas` | `clase` | Validar clase evaluada |

## Eureka

Eureka se ejecuta en:

```text
http://localhost:8761
```

Los microservicios se registran con `spring.application.name`, por ejemplo:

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

`lb://` indica que el Gateway busca el servicio en Eureka y balancea hacia la instancia disponible.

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

Cambiar `8084` por el puerto del servicio que se quiera revisar.

## Ejecucion Recomendada

La forma mas simple para una demostracion es ejecutar el script principal:

```powershell
.\scripts\start-spartangym.ps1
```

El script intenta iniciar primero con Docker Compose. Si Docker no esta disponible, usa el modo local con H2, que no requiere MySQL instalado.

Si Windows bloquea scripts PowerShell, ejecutar:

```powershell
.\start-spartangym.cmd
```

Verificar que todo responde:

```powershell
.\scripts\verify-spartangym.ps1
```

Alternativa sin bloqueo de politicas:

```powershell
.\verify-spartangym.cmd
```

Detener todo:

```powershell
.\scripts\stop-all.ps1
```

Alternativa sin bloqueo de politicas:

```powershell
.\stop-spartangym.cmd
```

## Ejecucion Local Sin Docker

Requisitos:

- JDK 21
- Maven
- No requiere MySQL si se usa el perfil `local`

Ejecutar todos los servicios en Windows:

```powershell
.\scripts\run-all.ps1
```

Ese script ejecuta los microservicios con `SPRING_PROFILES_ACTIVE=local` y cada servicio usa una base H2 en memoria.

Detener servicios locales:

```powershell
.\scripts\stop-all.ps1
```

## Ejecucion Con Docker Compose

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

## Pruebas

Ejecutar pruebas por microservicio:

```powershell
cd planes
mvn test
```

Ejecutar todos los microservicios desde la carpeta padre:

```powershell
$services = @('eureka-server','api-gateway','autentificacion','clase','inventario','finanzas','planes','rutinas','asistencia','reservas','notificaciones','resenas')
foreach ($s in $services) {
  Push-Location $s
  mvn test
  Pop-Location
}
```

## Endpoints Principales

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

## Evidencia Esperada Para Entrega

- Captura de `docker compose ps`.
- Captura de Eureka con servicios registrados.
- Captura de Swagger centralizado.
- Captura de al menos un endpoint probado.
- Captura de `mvn test` pasando.
- Captura de historial de commits por integrante.
- Enlace del repositorio GitHub.

## GitHub

Repositorio:

```text
https://github.com/Nicricht/spartangym-microservicios
```

Rama preparada:

```text
proyecto-final-entrega
```

