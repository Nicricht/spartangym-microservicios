# Eureka estilo PPT

Esta revision confirma que el proyecto cumple con lo principal del PowerPoint
de Eureka y agrega configuracion explicita para que se vea mas parecido al
ejemplo del profesor.

## Que pide el PowerPoint

- Un proyecto `eureka-server`.
- Eureka ejecutandose en el puerto `8761`.
- Clase principal con `@EnableEurekaServer`.
- Microservicios con dependencia `spring-cloud-starter-netflix-eureka-client`.
- Cada microservicio con `spring.application.name`.
- Cada microservicio apuntando a `http://localhost:8761/eureka/`.
- API Gateway usando `lb://NOMBRE-DEL-SERVICIO`.
- Ejecutar primero Eureka, luego microservicios y al final API Gateway.

## Estado del proyecto

- `eureka-server`: cumple.
- `api-gateway`: cumple y usa `lb://spartan-*`.
- Microservicios: cumplen porque tienen nombre, puerto, dependencia Eureka
  Client y `defaultZone`.
- Docker Compose: cumple porque levanta Eureka y pasa `EUREKA_URL` a los
  servicios.

## Que se agrego para dejarlo mas claro

- En `eureka-server/application.yml` se dejo explicito:
  - `register-with-eureka: false`
  - `fetch-registry: false`
  - `defaultZone`
  - `hostname`
  - logs de Eureka
- En `api-gateway/application.yml` se dejo explicito:
  - `register-with-eureka: true`
  - `fetch-registry: true`
  - `instance-id`
- En los microservicios se debe mantener:
  - `spring.application.name`
  - `server.port`
  - `eureka.client.service-url.defaultZone`
  - `eureka.instance.prefer-ip-address`

## Como probarlo rapido

Desde la carpeta principal del proyecto:

```bash
docker compose up --build
```

Luego abrir:

```text
http://localhost:8761
```

Captura esa pantalla. Deben aparecer servicios como:

- `SPARTAN-AUTENTIFICACION`
- `SPARTAN-CLASE`
- `SPARTAN-INVENTARIO`
- `SPARTAN-FINANZAS`
- `SPARTAN-PLANES`
- `SPARTAN-RUTINAS`
- `SPARTAN-ASISTENCIA`
- `SPARTAN-RESERVAS`
- `SPARTAN-NOTIFICACIONES`
- `SPARTAN-RESENAS`
- `SPARTAN-API-GATEWAY`

## Orden correcto para explicarlo

1. Eureka Server se prende en `8761`.
2. Cada microservicio se registra en Eureka con su nombre.
3. API Gateway tambien se registra en Eureka.
4. Gateway no llama a puertos fijos, llama con `lb://spartan-planes`,
   `lb://spartan-reservas`, etc.
5. Eureka le dice al Gateway donde esta cada microservicio.
