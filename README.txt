# SpartanGym

Sistema de gestión de gimnasio desarrollado con arquitectura de microservicios usando Spring Boot.

## Microservicios

- spartan-auth
- spartan-planes
- spartan-clase
- spartan-notificacion
- spartan-finanzas
- spartan-asistencia
- spartan-rutinas
- spartan-inventario
- spartan-reservas
- spartan-resenas

## Tecnologías

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Postman
- GitHub

## Descripción

El sistema permite gestionar usuarios, autenticación, planes, membresías, clases, reservas, pagos, asistencia, rutinas, inventario, reseñas y notificaciones.

Cada microservicio tiene su propia responsabilidad y su propia base de datos.

## Orden recomendado de ejecución

1. Activar MySQL.
2. Crear las bases de datos.
3. Ejecutar los microservicios.
4. Probar endpoints en Postman.

## Seguridad

El sistema considera autenticación, roles de usuario, encriptación de contraseñas y generación de token.