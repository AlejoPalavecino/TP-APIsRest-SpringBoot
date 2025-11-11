# Productos API

## Descripción
Proyecto desarrollado para la materia **Desarrollo de Software** que expone una API REST para administrar productos. Incluye CRUD completo, filtrado por categoría, actualización parcial de stock, validaciones con Bean Validation, persistencia sobre H2 en memoria y documentación automática con Springdoc OpenAPI.

## Tecnologías utilizadas
- Java 21
- Spring Boot 3.3.5 (Web, Data JPA, Validation)
- Base de datos H2 (modo in-memory)
- Springdoc OpenAPI 2.6.0 / Swagger UI
- Maven Wrapper

## Requisitos previos
1. JDK 21 configurado en el `PATH`.
2. Git para clonar el repositorio.
3. Opcional: IDE (IntelliJ, VS Code, Eclipse) para facilitar el desarrollo.

## Cómo clonar y ejecutar
```bash
git clone https://github.com/AlbertoCortez/productos.git
cd productos/productos

# Linux / macOS
./mvnw clean spring-boot:run

# Windows
mvnw clean spring-boot:run
```
La aplicación se levanta en `http://localhost:8080`.

## Tabla de endpoints
| Método | Ruta | Body | Descripción |
|--------|------|------|-------------|
| GET    | `/api/productos` | — | Lista todos los productos. |
| GET    | `/api/productos/{id}` | — | Obtiene un producto por ID. |
| GET    | `/api/productos/categoria/{categoria}` | — | Filtra productos por categoría (`ELECTRONICA`, `ROPA`, `ALIMENTOS`, `HOGAR`, `DEPORTES`). |
| POST   | `/api/productos` | `ProductoDTO` | Crea un producto (requiere validaciones de nombre, precio, stock y categoría). |
| PUT    | `/api/productos/{id}` | `ProductoDTO` | Actualiza por completo un producto existente. |
| PATCH  | `/api/productos/{id}/stock` | `ActualizarStockDTO` | Actualiza sólo el stock. |
| DELETE | `/api/productos/{id}` | — | Elimina un producto (204 No Content). |

## Acceso a Swagger UI
1. Levanta la aplicación.
2. Abre `http://localhost:8080/swagger-ui/index.html`.
3. Desde allí podés inspeccionar y probar todos los endpoints con sus descripciones y modelos.

## Acceso a la consola H2
1. Levanta la aplicación.
2. Abre `http://localhost:8080/h2-console`.
3. Configura los campos:
   - **JDBC URL:** `jdbc:h2:mem:productosdb`
   - **User Name:** `sa`
   - **Password:** *(vacío)*
4. Conectate para ver/consultar las tablas generadas automáticamente (`PRODUCTO`, etc.).

## Conclusiones personales
> _“Este trabajo me permitió integrar en un mismo proyecto conceptos clave de Spring Boot: entidades JPA, validaciones, repositorios, servicios con lógica de negocio, controladores REST y manejo centralizado de errores. Además incorporé documentación viva con Swagger y practiqué el uso de H2 para prototipar rápido sin depender de una base externa.”_  
**Palavecino Alejo — Legajo 51018**
