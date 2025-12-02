# Convertidor de URL de Render Postgres a JDBC (Java)

Este proyecto incluye una utilidad en Java que convierte automáticamente una **URL de Postgres generada por Render** al formato requerido por **Spring Boot (JDBC)**.

## Render entrega URLs como:

    postgresql://usuario:password@host:5432/base

## Pero Spring Boot necesita:

    jdbc:postgresql://host:5432/base

Para evitar errores y configuraciones manuales, este convertidor hace el proceso de forma automática.

---

## Características

- Convierte URLs de **Render Internal** y **Render External**.
- Mantiene **usuario**, **contraseña**, **host**, **puerto** y **base de datos**.
- Compatible con Spring Boot y cualquier configuración JDBC.
- Código simple y fácil de integrar.