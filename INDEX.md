# 📚 Índice de Documentación - School Management API

Bienvenido a la **API de Gestión de Escuelas y Estudiantes**. Este archivo te guiará a través de toda la documentación.

---

## 🚀 Inicio Rápido

**¿Quieres empezar ahora?** Lee esto primero:

1. **[SETUP.md](SETUP.md)** - Guía de instalación rápida
   - Requisitos mínimos
   - Pasos para ejecutar localmente
   - Pasos para ejecutar con Docker Compose
   - Troubleshooting básico

---

## 📖 Documentación Completa

### Para Desarrolladores

- **[README.md](README.md)** - Documentación completa del proyecto
  - Características principales
  - Requisitos detallados
  - Instrucciones de instalación
  - Ejemplos de uso prácticos
  - Estructura del proyecto
  - Configuración de desarrollo
  - Troubleshooting avanzado

### Para Usuarios de la API

- **[API.md](API.md)** - Referencia completa de endpoints
  - Descripción de todos los endpoints
  - Ejemplos de request y response
  - Códigos de error
  - Parámetros de paginación
  - Flujo de trabajo ejemplo

### Estado del Proyecto

- **[PROYECTO_COMPLETADO.md](PROYECTO_COMPLETO.md)** - Resumen ejecutivo
  - Lista de características implementadas
  - Tecnología utilizada
  - Validaciones implementadas
  - Artefactos entregados
  - Requisitos cumplidos

---

## 🧪 Ejemplos de Uso

### Script de Pruebas Automático

```bash
# Para Linux/Mac
bash examples.sh

# Para Windows (con Git Bash o WSL)
bash examples.sh
```

Este script ejecuta:
- Creación de escuelas
- Creación de estudiantes
- Búsquedas
- Inscripción asincrónica
- Actualizaciones y eliminaciones
- Validaciones de errores

Ver: **[examples.sh](examples.sh)**

### Ejemplos Manuales con curl

```bash
# Crear escuela
curl -X POST http://localhost:8080/api/schools \
  -H "Content-Type: application/json" \
  -d '{"name":"Mi Colegio","capacity":100}'

# Crear estudiante
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Juan Pérez","schoolId":1}'

# Inscribir estudiante (async)
curl -X POST http://localhost:8080/api/students/enroll \
  -H "Content-Type: application/json" \
  -d '{"studentId":1,"schoolId":1}'
```

Para más ejemplos, ver **[API.md](API.md)**

---

## 🏗️ Estructura del Proyecto

```
school-management-api/
├── src/
│   └── main/
│       ├── java/org/example/
│       │   ├── SchoolManagementApplication.java
│       │   ├── config/
│       │   │   └── AsyncConfig.java
│       │   ├── controller/
│       │   │   ├── SchoolController.java
│       │   │   └── StudentController.java
│       │   ├── service/
│       │   │   ├── SchoolService.java
│       │   │   └── StudentService.java
│       │   ├── entity/
│       │   │   ├── School.java
│       │   │   ├── Student.java
│       │   │   └── EnrollmentTask.java
│       │   ├── repository/
│       │   │   ├── SchoolRepository.java
│       │   │   ├── StudentRepository.java
│       │   │   └── EnrollmentTaskRepository.java
│       │   └── dto/
│       │       ├── SchoolDTO.java
│       │       ├── StudentDTO.java
│       │       ├── EnrollmentDTO.java
│       │       └── EnrollmentStatusDTO.java
│       └── resources/
│           └── application.yml
├── Dockerfile
├── docker-compose.yml
├── build.gradle.kts
├── README.md
├── SETUP.md
├── API.md
├── PROYECTO_COMPLETADO.md
├── INDEX.md (este archivo)
└── examples.sh
```

---

## 🐳 Opciones de Ejecución

### Opción 1: Docker Compose (Recomendado)

```bash
# Clonar/navegar al proyecto
cd test

# Construir e iniciar
docker-compose up --build

# La API estará en http://localhost:8080/api
# Swagger UI en http://localhost:8080/api/swagger-ui.html
```

### Opción 2: Localmente con Gradle

```bash
# Requisitos: Java 11+ y PostgreSQL corriendo

# Crear base de datos
createdb school_db

# Compilar
./gradlew build -x test

# Ejecutar
./gradlew bootRun

# API en http://localhost:8080/api
```

### Opción 3: JAR Ejecutable

```bash
# Compilar JAR
./gradlew bootJar

# Ejecutar
java -jar build/libs/test-1.0-SNAPSHOT.jar
```

---

## 🔗 Links Útiles

- **Swagger UI (cuando está corriendo)**: http://localhost:8080/api/swagger-ui.html
- **API Base URL**: http://localhost:8080/api
- **PostgreSQL**: localhost:5432

### Credenciales por Defecto (Docker)
- Usuario: `postgres`
- Contraseña: `postgres`
- Base de datos: `school_db`

---

## 📋 Stack Tecnológico

| Componente | Versión | Rol |
|-----------|---------|-----|
| Spring Boot | 2.7.14 | Framework web |
| Java | 11+ | Lenguaje |
| PostgreSQL | 13+ | Base de datos |
| Gradle | 8.x | Build tool |
| Springdoc | 1.7.0 | Swagger/OpenAPI |
| Lombok | Latest | Code generation |
| Docker | Latest | Containerización |

---

## ✅ Características Principales

- ✅ **CRUD Completo**: Escuelas y Estudiantes
- ✅ **Búsqueda**: Por nombre (case-insensitive)
- ✅ **Paginación**: Todos los endpoints de lista
- ✅ **Validaciones**: Capacidad, nombres únicos, relaciones
- ✅ **Inscripción Asincrónica**: Con seguimiento de estado
- ✅ **Documentación Interactiva**: Swagger UI
- ✅ **Códigos HTTP Apropiados**: 201, 202, 204, 400, 404, 409
- ✅ **Docker**: Dockerfile y docker-compose incluidos
- ✅ **Manejo de Errores**: Mensajes específicos

---

## 🎯 Flujo de Trabajo Típico

### 1. Iniciar la aplicación

```bash
docker-compose up --build
# o
./gradlew bootRun
```

### 2. Acceder a Swagger UI

```
http://localhost:8080/api/swagger-ui.html
```

### 3. Crear escuela

```json
POST /api/schools
{
  "name": "Mi Colegio",
  "capacity": 100
}
```

### 4. Crear estudiante

```json
POST /api/students
{
  "name": "Juan Pérez",
  "schoolId": 1
}
```

### 5. Inscribir estudiante (async)

```json
POST /api/students/enroll
{
  "studentId": 1,
  "schoolId": 1
}
```

### 6. Verificar estado

```
GET /api/students/enrollment/{enrollmentId}/status
```

---

## 🆘 Ayuda y Troubleshooting

### Pregunta: ¿Cómo accedo a la documentación de la API?

**Respuesta**: Abre Swagger UI en `http://localhost:8080/api/swagger-ui.html` cuando la app esté corriendo.

### Pregunta: ¿Puedo cambiar el puerto de la API?

**Respuesta**: Sí, edita `src/main/resources/application.yml`:
```yaml
server:
  port: 8081
```

### Pregunta: ¿Cómo cambio las credenciales de PostgreSQL?

**Respuesta**: Edita `docker-compose.yml` o `application.yml`:
```yaml
spring:
  datasource:
    username: nuevo_usuario
    password: nueva_contraseña
```

### Pregunta: ¿Hay tests?

**Respuesta**: Corre los tests con:
```bash
./gradlew test
```

Para ver más preguntas frecuentes, consulta **[README.md](README.md)** sección "Troubleshooting".

---

## 📚 Guía de Lectura Recomendada

### Según tu rol:

**🏃 Quiero iniciar rápido**
1. [SETUP.md](SETUP.md)
2. [examples.sh](examples.sh)
3. [API.md](API.md)

**👨‍💻 Soy desarrollador**
1. [README.md](README.md)
2. [PROYECTO_COMPLETADO.md](PROYECTO_COMPLETO.md)
3. Código fuente en `src/main/java`

**🔍 Necesito referencia de endpoints**
1. [API.md](API.md)
2. Swagger UI en http://localhost:8080/api/swagger-ui.html

**📊 Necesito entender la arquitectura**
1. [PROYECTO_COMPLETADO.md](PROYECTO_COMPLETO.md)
2. [README.md](README.md) - Sección "Estructura del Proyecto"
3. Código fuente

---

## 🔄 Próximos Pasos

### Desarrollo
- [ ] Agregar autenticación JWT
- [ ] Escribir tests unitarios e integración
- [ ] Agregar CI/CD (GitHub Actions)
- [ ] Implementar cacheo (Redis)
- [ ] Agregar métricas (Prometheus)

### Despliegue
- [ ] Configurar para producción
- [ ] Agregar https/SSL
- [ ] Configurar backups de BD
- [ ] Implementar logging centralizado
- [ ] Agregar monitoring

---

## 📞 Contacto y Soporte

Para problemas o preguntas:

1. Revisa la sección "Troubleshooting" en [README.md](README.md)
2. Consulta los ejemplos en [examples.sh](examples.sh)
3. Revisa la documentación de endpoints en [API.md](API.md)
4. Crea un issue en el repositorio

---

## 📄 Licencia

Este proyecto está bajo licencia MIT.

---

## 🎉 ¡Listo!

**Tu API está completamente desarrollada y documentada.** 

Elige tu opción de despliegue favorita en [SETUP.md](SETUP.md) y ¡comienza!

¿Preguntas? Consulta la documentación apropiada arriba. ✨

