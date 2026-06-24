# Instrucciones de Entrega - Evaluacion 3

## Estructura Recomendada

La carpeta padre del proyecto debe entregarse con esta organizacion:

```text
SpartanGym/
  autentificacion/
  clase/
  inventario/
  finanzas/
  planes/
  rutinas/
  asistencia/
  reservas/
  notificaciones/
  resenas/
  eureka-server/
  api-gateway/
  docker-compose.yml
  README.md
  evidencia-commits/
  instrucciones-entrega.md
```

## Antes de Presentar

1. Abrir Docker Desktop.
2. Entrar a la carpeta del proyecto.
3. Ejecutar:

```powershell
docker compose up --build -d
```

4. Verificar contenedores:

```powershell
docker compose ps
```

5. Abrir Eureka:

```text
http://localhost:8761
```

6. Abrir Swagger:

```text
http://localhost:8090/swagger-ui.html
```

7. Probar endpoints desde Swagger o desde el Gateway.

## Evidencia de Commits

Cada integrante debe guardar capturas en `evidencia-commits/`.

Historial general:

```powershell
git log --oneline --graph --decorate --all
```

Historial por integrante:

```powershell
git log --oneline --author="Nombre Integrante"
```

Tambien se recomienda capturar:

```powershell
git status
git branch
git remote -v
```

## Que Mostrar al Profesor

1. README con arquitectura.
2. Eureka con microservicios registrados.
3. Gateway funcionando.
4. Swagger centralizado.
5. Un endpoint GET funcionando.
6. Un endpoint POST si hay datos preparados.
7. Una prueba unitaria con Mockito.
8. Docker Compose levantando todo.
9. Historial de commits.

