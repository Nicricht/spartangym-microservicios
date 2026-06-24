# Swagger/OpenAPI estilo PPT

Esta entrega deja la documentacion Swagger mas parecida al PowerPoint del profesor.

## Que se agrega

- `@Tag` en los controllers para agrupar endpoints en Swagger UI.
- `@Operation` para explicar que hace cada endpoint principal.
- `@ApiResponses` y `@ApiResponse` para mostrar codigos HTTP esperados.

## Microservicios cubiertos

- `autentificacion`
- `autentificacion`: autenticacion y usuarios
- `planes`
- `membresias`
- `reservas`
- `clases`
- `asistencias`
- `finanzas`: pagos, deudas y boletas
- `inventario`: productos y equipos
- `notificaciones`
- `rutinas`
- `resenas`

## Como aplicarlo rapido

1. Descomprime `swagger-openapi-profesor.zip`.
2. Entra a la carpeta descomprimida `swagger-openapi-profesor`.
3. Copia las carpetas del proyecto:
   `asistencia`, `autentificacion`, `clase`, `finanzas`, `inventario`,
   `notificaciones`, `planes`, `reservas`, `rutinas`, `resenas`,
   `eureka-server` y `api-gateway`.
4. Pegalas dentro de la carpeta principal de tu proyecto, donde ya existen esas
   mismas carpetas.
5. Cuando Windows pregunte, elige `Reemplazar los archivos en el destino`.

## Evidencia para el profesor

Abrir un microservicio, por ejemplo `planes`, y ejecutar:

```bash
mvn spring-boot:run
```

Luego abrir:

```text
http://localhost:8084/swagger-ui/index.html
```

Debe verse el nombre del grupo, el resumen del endpoint y los codigos de respuesta.

## Eureka tambien queda cubierto

Para Eureka se agrego una guia aparte:

```text
docs/eureka-verificacion-profesor.md
```

Esa guia explica como comprobar que Eureka corre en `8761`, que los
microservicios se registran y que el Gateway usa rutas `lb://`.
