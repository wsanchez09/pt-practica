# pt-practica

## Desarrollo con Dev Container

Abre el repositorio en VS Code y selecciona **Reopen in Container**. El entorno
inicia los dos microservicios y sus bases PostgreSQL:

- Clientes-personas: http://localhost:8080/api (ej. `GET /api/clientes`)
- Clientes-movimientos: http://localhost:8081/api (ej. `GET /api/cuentas`, `GET /api/movimientos`)
- Swagger UI personas: http://localhost:8080/api/swagger-ui/index.html
- Swagger UI movimientos: http://localhost:8081/api/swagger-ui/index.html
- OpenAPI JSON: `http://localhost:<puerto>/api/v3/api-docs` (8080 para personas, 8081 para movimientos)
- PostgreSQL de personas: `localhost:5434`
- PostgreSQL de movimientos: `localhost:5435`

Al guardar cambios Java, la extensión de Java compila automáticamente. Spring
Boot DevTools detecta los cambios compilados y reinicia la aplicación dentro del
contenedor; no es necesario detener ni volver a crear los servicios.

También se puede iniciar el entorno desde la raíz con `docker compose up --build`
y detenerlo con `docker compose down`.
