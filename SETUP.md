# Guía Rápida de Instalación

## Requisitos Mínimos

- **Java 11 o superior** (probado con Java 11+)
- **PostgreSQL 12 o superior**
- **Docker y Docker Compose** (opcional, para ejecutar con contenedores)

## Pasos Rápidos para Ejecutar Localmente

### 1. Configurar PostgreSQL

```bash
# Crear la base de datos
createdb school_db

# O usando psql
psql -U postgres -c "CREATE DATABASE school_db;"
```

### 2. Compilar el Proyecto

```bash
# En Windows
gradlew.bat build -x test

# En Linux/Mac
./gradlew build -x test
```

### 3. Ejecutar la Aplicación

```bash
# En Windows
gradlew.bat bootRun

# En Linux/Mac
./gradlew bootRun
```

### 4. Acceder a la API

- **API REST**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html

## Ejecución con Docker Compose

```bash
# Construir e iniciar
docker-compose up --build

# Detener
docker-compose down
```

La API estará disponible en `http://localhost:8080/api`

## Credenciales PostgreSQL (por defecto)

- **Usuario**: postgres
- **Contraseña**: postgres
- **Base de datos**: school_db
- **Puerto**: 5432

Para cambiar estas credenciales, editar `src/main/resources/application.yml`

## Pruebas Rápidas

### Crear una escuela

```bash
curl -X POST http://localhost:8080/api/schools \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Mi Colegio",
    "capacity": 100
  }'
```

### Crear un estudiante

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Juan Pérez",
    "schoolId": 1
  }'
```

### Inscribir estudiante (Asincrónico)

```bash
curl -X POST http://localhost:8080/api/students/enroll \
  -H "Content-Type: application/json" \
  -d '{
    "studentId": 1,
    "schoolId": 1
  }'
```

## Troubleshooting

**Error: "Address already in use (port 8080)"**

Cambiar el puerto en `application.yml`:
```yaml
server:
  port: 8081
```

**Error: "Database connection refused"**

Verificar que PostgreSQL esté corriendo:
```bash
# En Windows
netstat -ano | findstr :5432

# En Linux/Mac
lsof -i :5432
```

**Error: "Java version not supported"**

Verificar versión de Java:
```bash
java -version
```

Debe ser Java 11 o superior. Para actualizar, descargar de https://adoptopenjdk.net/

## Para Desarrolladores

Ver `README.md` para:
- Documentación completa de la API
- Estructura del proyecto
- Ejemplos de uso avanzados
- Configuración de desarrollo
- Variables de entorno

