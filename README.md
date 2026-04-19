# School Management API

Una API REST simple para gestionar escuelas y estudiantes, con soporte para operaciones asincrónicas de inscripción.

## Características

- **Gestión de Escuelas**: Crear, leer, actualizar y eliminar escuelas
- **Gestión de Estudiantes**: Crear, leer, actualizar y eliminar estudiantes
- **Búsqueda**: Buscar escuelas y estudiantes por nombre (case-insensitive)
- **Inscripción Asincrónica**: Inscribir estudiantes de forma asincrónica con seguimiento del estado
- **Validación**: Validación de capacidad máxima de escuelas y manejo de errores apropiado
- **Paginación**: Todos los endpoints que retornan múltiples recursos soportan paginación
- **Swagger UI**: Documentación interactiva de la API
- **PostgreSQL**: Base de datos relacional
- **Docker**: Imagen Docker y docker-compose para fácil despliegue

## Requisitos

- Java 17 o superior
- PostgreSQL 12 o superior (si se ejecuta localmente)
- Docker y Docker Compose (para la opción containerizada)

## Instalación y Ejecución

### Opción 1: Con Docker Compose (Recomendado)

```bash
# Clonar el repositorio
git clone https://github.com/dcoral/school-management-api.git
cd schoolManagementApi

# Construir y ejecutar con Docker Compose
docker-compose up --build

# La API estará disponible en http://localhost:8080/api
# Swagger UI estará en http://localhost:8080/api/swagger-ui.html
```

### Opción 2: Localmente con PostgreSQL

**Paso 1: Configurar PostgreSQL**

```bash
# Crear la base de datos
createdb school_db

# O usando psql:
psql -U postgres -c "CREATE DATABASE school_db;"
```

**Paso 2: Configurar credenciales (opcional)**

Editar `src/main/resources/application.yml` si usas usuario/contraseña diferente:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/school_db
    username: tu_usuario
    password: tu_contraseña
```

**Paso 3: Ejecutar la aplicación**

```bash
# Compilar y ejecutar
./gradlew bootRun

# O si estás en Windows
gradlew.bat bootRun
```

La API estará disponible en `http://localhost:8080/api`

## Documentación de la API

### Swagger UI

Una vez que la aplicación esté corriendo, accede a la documentación interactiva en:

```
http://localhost:8080/api/swagger-ui.html
```

### Endpoints Principales

#### Escuelas

- `POST /api/schools` - Crear escuela
- `GET /api/schools` - Obtener todas las escuelas (paginado)
- `GET /api/schools/{id}` - Obtener escuela por ID
- `GET /api/schools/search?name=...` - Buscar escuelas por nombre
- `PUT /api/schools/{id}` - Actualizar escuela
- `DELETE /api/schools/{id}` - Eliminar escuela

#### Estudiantes

- `POST /api/students` - Crear estudiante
- `GET /api/students` - Obtener todos los estudiantes (paginado)
- `GET /api/students/{id}` - Obtener estudiante por ID
- `GET /api/students/school/{schoolId}` - Obtener estudiantes de una escuela
- `GET /api/students/school/{schoolId}/search?name=...` - Buscar estudiantes por nombre
- `PUT /api/students/{id}` - Actualizar estudiante
- `DELETE /api/students/{id}` - Eliminar estudiante

#### Inscripciones Asincrónicas

- `POST /api/students/enroll` - Iniciar proceso de inscripción asincrónico
- `GET /api/students/enrollment/{enrollmentId}/status` - Obtener estado de la inscripción

## Ejemplos de Uso

### 1. Crear una escuela

```bash
curl -X POST http://localhost:8080/api/schools \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Colegio San José",
    "capacity": 100
  }'
```

Respuesta (201):
```json
{
  "id": 1,
  "name": "Colegio San José",
  "capacity": 100,
  "enrolledCount": 0
}
```

### 2. Crear un estudiante

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Juan García",
    "schoolId": 1
  }'
```

Respuesta (201):
```json
{
  "id": 1,
  "name": "Juan García",
  "schoolId": 1
}
```

### 3. Inscribir estudiante de forma asincrónica

```bash
curl -X POST http://localhost:8080/api/students/enroll \
  -H "Content-Type: application/json" \
  -d '{
    "studentId": 1,
    "schoolId": 1
  }'
```

Respuesta (202):
```json
{
  "enrollmentId": "550e8400-e29b-41d4-a716-446655440000",
  "status": "PENDING",
  "message": "Enrollment process started",
  "finished": false
}
```

### 4. Verificar estado de inscripción

```bash
curl http://localhost:8080/api/students/enrollment/550e8400-e29b-41d4-a716-446655440000/status
```

Respuesta (cuando está en progreso):
```json
{
  "enrollmentId": "550e8400-e29b-41d4-a716-446655440000",
  "status": "PENDING",
  "message": "Enrollment in progress...",
  "finished": false
}
```

Respuesta (cuando se completó):
```json
{
  "enrollmentId": "550e8400-e29b-41d4-a716-446655440000",
  "status": "SUCCESS",
  "message": "Student successfully enrolled in school: Colegio San José",
  "finished": true,
  "successful": true
}
```

### 5. Buscar escuelas

```bash
curl "http://localhost:8080/api/schools/search?name=San&page=0&size=20"
```

### 6. Obtener estudiantes de una escuela

```bash
curl "http://localhost:8080/api/students/school/1?page=0&size=20"
```

## Manejo de Errores

La API retorna códigos HTTP apropiados:

- **409 Conflict**: Intento de crear escuela con nombre duplicado, o inscribir estudiante cuando la escuela está llena
- **404 Not Found**: Recurso no encontrado
- **400 Bad Request**: Validación fallida en los datos enviados
- **202 Accepted**: Operación asincrónica iniciada

Ejemplo de respuesta de error:

```json
{
  "timestamp": "2024-04-16T10:30:00Z",
  "status": 409,
  "error": "Conflict",
  "message": "School with name 'Colegio San José' already exists"
}
```

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/org/example/
│   │   ├── Main.java                    # Punto de entrada
│   │   ├── config/
│   │   │   └── AsyncConfig.java         # Configuración de ejecución asincrónica
│   │   ├── controller/
│   │   │   ├── SchoolController.java    # Endpoints de escuelas
│   │   │   └── StudentController.java   # Endpoints de estudiantes
│   │   ├── dto/
│   │   │   ├── SchoolDTO.java
│   │   │   ├── StudentDTO.java
│   │   │   ├── EnrollmentDTO.java
│   │   │   └── EnrollmentStatusDTO.java
│   │   ├── entity/
│   │   │   ├── School.java
│   │   │   ├── Student.java
│   │   │   └── EnrollmentTask.java
│   │   ├── repository/
│   │   │   ├── SchoolRepository.java
│   │   │   ├── StudentRepository.java
│   │   │   └── EnrollmentTaskRepository.java
│   │   └── service/
│   │       ├── SchoolService.java
│   │       └── StudentService.java
│   └── resources/
│       └── application.yml              # Configuración de la aplicación
├── test/                               # Tests (para futuro desarrollo)
├── build.gradle.kts                    # Configuración de Gradle
├── settings.gradle.kts
├── Dockerfile                          # Construcción de imagen Docker
└── docker-compose.yml                  # Orquestación con PostgreSQL
```

## Tecnología Utilizada

- **Spring Boot 3.2.4**: Framework web
- **Spring Data JPA**: ORM para acceso a base de datos
- **PostgreSQL**: Base de datos
- **Springdoc OpenAPI**: Integración con Swagger
- **Lombok**: Generación de código boilerplate
- **Jakarta Validation**: Validación de datos
- **Gradle**: Herramienta de construcción

## Configuración de Desarrollo

### Variables de Entorno

Puedes sobrescribir la configuración usando variables de entorno:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/school_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=postgres
```

### Modo de Base de Datos

En `application.yml`, el parámetro `hibernate.ddl-auto` está configurado a `create-drop` para desarrollo:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: create-drop  # Recrea la BD en cada reinicio
```

Para producción, cambiar a `validate` o `update`.

## Testing

Para ejecutar los tests:

```bash
./gradlew test
```

## Construcción

### Compilar

```bash
./gradlew build
```

### Crear JAR ejecutable

```bash
./gradlew bootJar
```

El JAR estará en `build/libs/test-1.0-SNAPSHOT.jar`

### Crear imagen Docker

```bash
docker build -t school-management-api:latest .
```

## Despliegue

### Con Docker Compose

```bash
docker-compose up -d
```

### En Kubernetes (ejemplo)

```bash
kubectl apply -f deployment.yaml
```

## Solución de Problemas

### Error: "cannot connect to the database"

Verificar que PostgreSQL está corriendo:
```bash
# Con Docker Compose
docker-compose ps

# O localmente
psql -h localhost -U postgres -c "\l"
```

### Error: "Address already in use"

El puerto 8080 o 5432 ya está en uso. Cambiar en `application.yml` o `docker-compose.yml`

### Base de datos no se inicializa

Verificar los logs:
```bash
docker-compose logs -f app
```

## Contribuir

1. Fork el proyecto
2. Crear una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## Licencia

Este proyecto está bajo licencia MIT. Ver `LICENSE` para más detalles.

## Autor

Anonimo ;)

## Soporte

Para preguntas o problemas, crear un issue en el repositorio.

