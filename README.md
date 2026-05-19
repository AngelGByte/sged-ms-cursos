# ms-cursos — SGED Colegio Bernardo O'Higgins

Microservicio de **Cursos y Asistencia** del Sistema Integral de Gestión Estudiantil Digital.

## Tecnologías
- Java 17 · Spring Boot 3.2.5 · Maven · WAR
- Spring Data JPA · MySQL 8
- SpringDoc OpenAPI (Swagger UI)
- Lombok

## Puerto
`8083`

## Base de datos
`sged_cursos` — se crea automáticamente

## Prerequisitos
- JDK 17+ · Maven 3.8+ · MySQL 8 (root / system)

## Instalación y ejecución

```bash
git clone https://github.com/tu-org/ms-cursos.git
cd ms-cursos
mvn clean install
mvn spring-boot:run
```

## Swagger UI
```
http://localhost:8083/swagger-ui.html
```

## Endpoints — Cursos

| Método | URL | Descripción |
|--------|-----|-------------|
| POST | `/api/cursos` | Crear curso |
| GET | `/api/cursos` | Listar cursos activos |
| GET | `/api/cursos/{id}` | Buscar por ID |
| GET | `/api/cursos/anio/{anio}` | Filtrar por año |
| PUT | `/api/cursos/{id}` | Actualizar curso |
| DELETE | `/api/cursos/{id}` | Desactivar curso |

## Endpoints — Asistencia

| Método | URL | Descripción |
|--------|-----|-------------|
| POST | `/api/asistencias` | Registrar asistencia |
| GET | `/api/asistencias/curso/{id}/fecha/{fecha}` | Asistencia del día |
| GET | `/api/asistencias/estudiante/{id}` | Historial del estudiante |
| GET | `/api/asistencias/resumen/{estudianteId}` | % asistencia |

## Estados de Asistencia
`PRESENTE` · `AUSENTE` · `TARDANZA` · `JUSTIFICADO`

## Pruebas unitarias
```bash
mvn test
```

## Patrones de diseño aplicados
- **Repository Pattern**: `CursoRepository` y `AsistenciaRepository`
- **Service Layer**: cálculo de porcentaje de asistencia
- **DTO interno**: Request/Response dentro del Service
