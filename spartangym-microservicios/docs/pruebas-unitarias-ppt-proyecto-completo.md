# Pruebas unitarias estilo PPT en todo el proyecto

Esta carpeta agrega pruebas unitarias de Controller siguiendo el estilo del PPT del profesor.

Patron usado:

- `@WebMvcTest(Controller.class)`: levanta solo el Controller.
- `@AutoConfigureMockMvc(addFilters = false)`: evita que seguridad/JWT bloquee la prueba.
- `MockMvc`: simula peticiones HTTP.
- `@MockitoBean`: crea un Service falso.
- `when(...).thenReturn(...)`: define la respuesta falsa del Service.
- `mockMvc.perform(...)`: ejecuta la peticion simulada.
- `andExpect(status()...)`: valida el codigo HTTP esperado.

## Microservicios cubiertos

- `planes`: `PlanControllerTest`, `MembresiaControllerTest`.
- `asistencia`: `AsistenciaControllerTest`.
- `autentificacion`: `AuthControllerTest`, `UsuarioControllerTest`.
- `clase`: `ClaseControllerTest`.
- `finanzas`: `PagoControllerTest`, `DeudaControllerTest`, `BoletaControllerTest`.
- `inventario`: `ProductoControllerTest`, `EquipoControllerTest`.
- `notificaciones`: `NotificacionControllerTest`.
- `reservas`: `ReservaControllerTest`.
- `rutinas`: `RutinaControllerTest`.
- `resenas`: `ResenaControllerTest`.

## Como probar

Ejecuta las pruebas desde cada microservicio:

```bash
cd planes
mvn test
```

Luego repite con `asistencia`, `autentificacion`, `clase`, `finanzas`, `inventario`, `notificaciones`, `reservas`, `rutinas` y `resenas`.

La evidencia que debes mostrar al profesor es la captura donde aparece `BUILD SUCCESS`.
