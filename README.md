# pt-practica

Solución de prueba técnica: 2 microservicios Spring Boot (Java 17) con PostgreSQL y RabbitMQ.

## Arquitectura

- **ms-clientes-personas** (`8080`, `/api`): CRUD de clientes (Persona/Cliente). Publica eventos de cliente a RabbitMQ.
- **ms-clientes-movimientos** (`8081`, `/api`): CRU de cuentas y movimientos, reporte de estado de cuenta. Consume eventos y mantiene réplica local de cliente.
- **Comunicación async:** RabbitMQ (cola `clientes.events`).
- **BD:** PostgreSQL separada por microservicio.

### Notas de arquitectura (rendimiento, escalabilidad, resiliencia)
- **Rendimiento:** consultas por rango/cliente en repositorios JPA; DTOs para evitar exponer entidades; transacciones de lectura para reportes.
- **Escalabilidad:** microservicios y BD desacopladas por dominio; comunicación asíncrona para sincronización de datos de cliente; servicios stateless (escalables horizontalmente detrás de balanceador).
- **Resiliencia:** manejo global de excepciones con respuestas JSON; validación de negocio (saldo no disponible) con rollback transaccional; healthchecks en Docker; replica local de cliente en movimientos para no depender de llamadas síncronas al consultar reportes.

## Endpoints principales

- Clientes: `GET/POST/PUT/DELETE http://localhost:8080/api/clientes`
- Cuentas: `GET/POST/PUT http://localhost:8081/api/cuentas`
- Movimientos: `GET/POST/PUT http://localhost:8081/api/movimientos`
- Reporte: `GET http://localhost:8081/api/reportes?clienteId=2&fechaInicio=2022-02-01&fechaFin=2022-02-28`
  - También acepta `cliente` y `fecha=yyyy-MM-dd,yyyy-MM-dd`.
- Swagger UI:
  - `http://localhost:8080/api/swagger-ui/index.html`
  - `http://localhost:8081/api/swagger-ui/index.html`

## Despliegue con Docker (entrega)

> `compose.yaml` se mantiene para el **devcontainer**. El despliegue usa `docker-compose.deploy.yml`.

### Requisitos
- Docker y Docker Compose

### Levantar
```bash
docker compose -f docker-compose.deploy.yml up --build -d
```

### Verificar
```bash
docker compose -f docker-compose.deploy.yml ps
```
Health:
- `http://localhost:8080/api/actuator/health`
- `http://localhost:8081/api/actuator/health`

### Datos iniciales
- El compose de despliegue carga scripts por BD desde:
  - `db/init/clientes-personas/init.sql`
  - `db/init/clientes-movimientos/init.sql`
- El entregable solicitado `BaseDatos.sql` (raíz) contiene el mismo esquema/datos (separado por secciones de microservicio).

### Validación (Postman)
1. Importar `Devsu-Banking.postman_collection.json`.
2. Variables: `baseUrlClientes=http://localhost:8080/api`, `baseUrlMovimientos=http://localhost:8081/api`.
3. Ejecutar casos 1-5 y F3 (saldo no disponible).

### Detener / limpiar
```bash
docker compose -f docker-compose.deploy.yml down
# reset total (borra datos)
docker compose -f docker-compose.deploy.yml down -v
```

## Desarrollo con Dev Container

Abre el repositorio en VS Code y selecciona **Reopen in Container**. El entorno
usa `compose.yaml` (devcontainer) e inicia los dos microservicios y sus bases PostgreSQL:

- Clientes-personas: http://localhost:8080/api (ej. `GET /api/clientes`)
- Clientes-movimientos: http://localhost:8081/api (ej. `GET /api/cuentas`, `GET /api/movimientos`)
- Swagger UI personas: http://localhost:8080/api/swagger-ui/index.html
- Swagger UI movimientos: http://localhost:8081/api/swagger-ui/index.html
- PostgreSQL de personas: `localhost:5434`
- PostgreSQL de movimientos: `localhost:5435`

También se puede iniciar el entorno dev con `docker compose up --build` y detenerlo con `docker compose down`.

## Pruebas

```bash
cd ms-clientes-personas && ./mvnw clean test
cd ms-clientes-movimientos && ./mvnw clean test
```

Incluye:
- Prueba unitaria de dominio `Cliente` (F5).
- Prueba de integración de movimientos API/DB (F6).
- Validación de documentación OpenAPI.
