# 🚀 EMPEZAR AQUÍ - School Management API

¡Bienvenido! Este es tu punto de partida para entender y ejecutar la API.

---

## ⚡ Opción Rápida (5 minutos)

### Si tienes Docker instalado:

```bash
cd schoolManagementApi
docker-compose up --build
```

✅ **Listo.** Accede a: http://localhost:8080/api/swagger-ui.html

---

## 📖 Guías según tu rol

### 👨‍💻 **Soy Desarrollador**

1. Lee: [README.md](README.md) - Documentación técnica completa
2. Revisa: `src/main/java/org/example/` - Estructura del código
3. Ejecuta: `./gradlew bootRun` (requiere Java 11+ y PostgreSQL)

### 🚀 **Necesito ejecutar la aplicación**

1. Lee: [SETUP.md](SETUP.md) - Guía paso a paso
2. Elige tu opción: Docker o local con PostgreSQL
3. Accede a Swagger UI en http://localhost:8080/api/swagger-ui.html

### 📡 **Necesito integrar la API**

1. Abre: [API.md](API.md) - Referencia completa de endpoints
2. Prueba: Swagger UI en http://localhost:8080/api/swagger-ui.html
3. Automatiza: [examples.sh](examples.sh) - Script de pruebas

### 📊 **Quiero entender qué se entregó**

1. Lee: [CHECKLIST.md](CHECKLIST.md) - Verificación de requisitos
2. Revisa: [PROYECTO_COMPLETADO.md](PROYECTO_COMPLETO.md) - Resumen ejecutivo
3. Consulta: [RESUMEN.txt](RESUMEN.txt) - Resumen ejecutivo en ASCII

### 🗂️ **Necesito navegar la documentación**

1. Ve a: [INDEX.md](INDEX.md) - Índice completo
2. Elige el documento que necesitas
3. Listo

---

## 🎯 Lo que obtuviste

✅ **API REST COMPLETA** con 15 endpoints
✅ **CRUD** de Escuelas y Estudiantes  
✅ **Inscripción Asincrónica** con seguimiento
✅ **Swagger UI** para probar la API interactivamente
✅ **Docker** - Listo para desplegar
✅ **Documentación** - Completa y detallada
✅ **Ejemplos** - Scripts de prueba

---

## 🐳 Las 3 Formas de Ejecutar

### 1️⃣ Docker Compose (⭐ Más fácil)

```bash
cd test
docker-compose up --build
```

### 2️⃣ Localmente con Gradle

```bash
createdb school_db
./gradlew bootRun
```

### 3️⃣ JAR Ejecutable

```bash
./gradlew bootJar
java -jar build/libs/test-1.0-SNAPSHOT.jar
```

---

## 🌐 URLs Útiles

| URL | Descripción |
|-----|-------------|
| `http://localhost:8080/api` | API REST base |
| `http://localhost:8080/api/swagger-ui.html` | Documentación interactiva |
| `localhost:5432` | PostgreSQL (Docker) |

---

## 💬 Ejemplos Rápidos

### Crear Escuela

```bash
curl -X POST http://localhost:8080/api/schools \
  -H "Content-Type: application/json" \
  -d '{"name":"Mi Colegio","capacity":100}'
```

### Crear Estudiante

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Juan","schoolId":1}'
```

### Inscribir Estudiante (Asincrónico)

```bash
curl -X POST http://localhost:8080/api/students/enroll \
  -H "Content-Type: application/json" \
  -d '{"studentId":1,"schoolId":1}'
```

### Ver Automáticamente (Script)

```bash
bash examples.sh
```

---

## 📚 Documentación Disponible

| Archivo | Para Qué |
|---------|----------|
| **[INDEX.md](INDEX.md)** | Navegar toda la documentación |
| **[README.md](README.md)** | Documentación técnica completa |
| **[SETUP.md](SETUP.md)** | Guía rápida de instalación |
| **[API.md](API.md)** | Referencia de todos los endpoints |
| **[PROYECTO_COMPLETADO.md](PROYECTO_COMPLETO.md)** | Resumen ejecutivo detallado |
| **[CHECKLIST.md](CHECKLIST.md)** | Verificación de requisitos |
| **[RESUMEN.txt](RESUMEN.txt)** | Resumen ejecutivo (ASCII) |

---

## ✅ Antes de Empezar

### Requisitos Mínimos

**Opción 1 (Docker):**
- [ ] Docker instalado
- [ ] Docker Compose instalado
- [ ] 10 GB espacio libre

**Opción 2 (Local):**
- [ ] Java 11 o superior: `java -version`
- [ ] PostgreSQL corriendo
- [ ] Port 8080 disponible

### Verificar Requisitos

```bash
# Verificar Java
java -version

# Verificar Docker (si lo usas)
docker --version
docker-compose --version

# Verificar PostgreSQL (si es local)
psql --version
```

---

## 🎓 Tu Camino

```
1. Elige tu formato de ejecución
   ├─ Docker (más fácil)
   ├─ Gradle (más control)
   └─ JAR (más portátil)

2. Lee la guía correspondiente
   ├─ SETUP.md (rápido)
   └─ README.md (detallado)

3. Ejecuta la aplicación
   └─ Sigue los pasos de tu guía

4. Accede a Swagger UI
   └─ http://localhost:8080/api/swagger-ui.html

5. ¡Comienza a usar la API!
   └─ Crea escuelas, estudiantes, etc.
```

---

## 🆘 Tengo un Problema

### "Address already in use"

```yaml
# Cambia el puerto en src/main/resources/application.yml
server:
  port: 8081
```

### "Cannot connect to database"

```bash
# Verifica que PostgreSQL esté corriendo
psql -U postgres -c "\l"
```

### "Docker command not found"

Instala Docker desde: https://docker.com

### Más preguntas

Consulta [README.md](README.md) - Sección "Troubleshooting"

---

## 🎉 ¿Listo?

### Próximos Pasos

1. ✅ Ejecuta: `docker-compose up --build`
2. ✅ Abre: http://localhost:8080/api/swagger-ui.html
3. ✅ ¡Disfruta!

### ¿Necesitas ayuda?

Todos los documentos están en este directorio:
- 📖 [README.md](README.md) - Completo
- ⚡ [SETUP.md](SETUP.md) - Rápido
- 📡 [API.md](API.md) - Endpoints

---

## 🌟 Features Incluidas

- ✅ 15 Endpoints REST
- ✅ Búsqueda por nombre
- ✅ Paginación
- ✅ Inscripción Asincrónica
- ✅ Swagger UI
- ✅ Docker
- ✅ PostgreSQL
- ✅ Validaciones completas
- ✅ Manejo de errores
- ✅ Documentación exhaustiva

---

**¿Qué esperas? ¡Vamos!** 🚀

Lee [SETUP.md](SETUP.md) y comienza en 5 minutos.

