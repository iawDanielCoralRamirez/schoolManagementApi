# API Documentation - School Management

## Base URL
```
http://localhost:8080/api
```

## Authentication
No se requiere autenticación (por defecto).

---

## Schools Endpoints

### 1. Create School
**POST** `/schools`

**Request:**
```json
{
  "name": "Colegio San José",
  "capacity": 100
}
```

**Response:** 201 Created
```json
{
  "id": 1,
  "name": "Colegio San José",
  "capacity": 100,
  "enrolledCount": 0
}
```

**Errors:**
- `409 Conflict`: School with this name already exists
- `400 Bad Request`: Invalid data (capacity must be 50-2000)

---

### 2. Get All Schools
**GET** `/schools?page=0&size=20`

**Response:** 200 OK
```json
{
  "content": [
    {
      "id": 1,
      "name": "Colegio San José",
      "capacity": 100,
      "enrolledCount": 5
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20,
    "totalElements": 1,
    "totalPages": 1
  }
}
```

**Query Parameters:**
- `page` (default: 0) - Page number (0-indexed)
- `size` (default: 20) - Page size

---

### 3. Get School by ID
**GET** `/schools/{id}`

**Response:** 200 OK
```json
{
  "id": 1,
  "name": "Colegio San José",
  "capacity": 100,
  "enrolledCount": 5
}
```

**Errors:**
- `404 Not Found`: School not found

---

### 4. Search Schools by Name
**GET** `/schools/search?name=San&page=0&size=20`

**Response:** 200 OK
```json
{
  "content": [
    {
      "id": 1,
      "name": "Colegio San José",
      "capacity": 100,
      "enrolledCount": 5
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20
  }
}
```

**Query Parameters:**
- `name` (required) - Search term (case-insensitive partial match)
- `page` (default: 0) - Page number
- `size` (default: 20) - Page size

---

### 5. Update School
**PUT** `/schools/{id}`

**Request:**
```json
{
  "name": "Colegio San José Updated",
  "capacity": 150
}
```

**Response:** 200 OK
```json
{
  "id": 1,
  "name": "Colegio San José Updated",
  "capacity": 150,
  "enrolledCount": 5
}
```

**Errors:**
- `404 Not Found`: School not found
- `409 Conflict`: Another school with this name exists

---

### 6. Delete School
**DELETE** `/schools/{id}`

**Response:** 204 No Content

**Errors:**
- `404 Not Found`: School not found

---

## Students Endpoints

### 1. Create Student
**POST** `/students`

**Request:**
```json
{
  "name": "Juan García",
  "schoolId": 1
}
```

**Response:** 201 Created
```json
{
  "id": 1,
  "name": "Juan García",
  "schoolId": 1
}
```

**Errors:**
- `404 Not Found`: School not found
- `400 Bad Request`: Invalid data

---

### 2. Get All Students
**GET** `/students?page=0&size=20`

**Response:** 200 OK
```json
{
  "content": [
    {
      "id": 1,
      "name": "Juan García",
      "schoolId": 1
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20,
    "totalElements": 1,
    "totalPages": 1
  }
}
```

---

### 3. Get Student by ID
**GET** `/students/{id}`

**Response:** 200 OK
```json
{
  "id": 1,
  "name": "Juan García",
  "schoolId": 1
}
```

**Errors:**
- `404 Not Found`: Student not found

---

### 4. Get Students by School
**GET** `/students/school/{schoolId}?page=0&size=20`

**Response:** 200 OK
```json
{
  "content": [
    {
      "id": 1,
      "name": "Juan García",
      "schoolId": 1
    },
    {
      "id": 2,
      "name": "María López",
      "schoolId": 1
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20
  }
}
```

**Errors:**
- `404 Not Found`: School not found

---

### 5. Search Students by School
**GET** `/students/school/{schoolId}/search?name=Juan&page=0&size=20`

**Response:** 200 OK
```json
{
  "content": [
    {
      "id": 1,
      "name": "Juan García",
      "schoolId": 1
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20
  }
}
```

**Errors:**
- `404 Not Found`: School not found

---

### 6. Update Student
**PUT** `/students/{id}`

**Request:**
```json
{
  "name": "Juan García Pérez",
  "schoolId": 2
}
```

**Response:** 200 OK
```json
{
  "id": 1,
  "name": "Juan García Pérez",
  "schoolId": 2
}
```

**Errors:**
- `404 Not Found`: Student or school not found

---

### 7. Delete Student
**DELETE** `/students/{id}`

**Response:** 204 No Content

**Errors:**
- `404 Not Found`: Student not found

---

## Async Enrollment Endpoints

### 1. Enroll Student (Async)
**POST** `/students/enroll`

**Request:**
```json
{
  "studentId": 1,
  "schoolId": 1
}
```

**Response:** 202 Accepted
```json
{
  "enrollmentId": "550e8400-e29b-41d4-a716-446655440000",
  "status": "PENDING",
  "message": "Enrollment process started",
  "finished": false
}
```

**Description:**
- Inicia un proceso asincrónico de inscripción
- El estudiante se inscribe en la escuela después de un tiempo aleatorio (3-10 segundos)
- La escuela debe tener capacidad disponible
- Retorna un ID de inscripción para consultar el estado

**Errors:**
- `404 Not Found`: Student or school not found

---

### 2. Get Enrollment Status
**GET** `/students/enrollment/{enrollmentId}/status`

**Response:** 200 OK (In Progress)
```json
{
  "enrollmentId": "550e8400-e29b-41d4-a716-446655440000",
  "status": "PENDING",
  "message": "Enrollment in progress...",
  "finished": false
}
```

**Response:** 200 OK (Success)
```json
{
  "enrollmentId": "550e8400-e29b-41d4-a716-446655440000",
  "status": "SUCCESS",
  "message": "Student successfully enrolled in school: Colegio San José",
  "finished": true,
  "successful": true
}
```

**Response:** 200 OK (Failed - School at capacity)
```json
{
  "enrollmentId": "550e8400-e29b-41d4-a716-446655440000",
  "status": "FAILED",
  "message": "School has reached maximum capacity (100 students)",
  "finished": true,
  "successful": false
}
```

**Errors:**
- `404 Not Found`: Enrollment task not found

---

## Error Responses

### 400 Bad Request
```json
{
  "timestamp": "2024-04-16T10:30:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed: ..."
}
```

### 404 Not Found
```json
{
  "timestamp": "2024-04-16T10:30:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "School not found with id: 999"
}
```

### 409 Conflict
```json
{
  "timestamp": "2024-04-16T10:30:00Z",
  "status": 409,
  "error": "Conflict",
  "message": "School with name 'Colegio San José' already exists"
}
```

---

## Rate Limiting & Pagination

All list endpoints support pagination with the following parameters:
- `page` - Zero-indexed page number (default: 0)
- `size` - Number of items per page (default: 20, max: 100)

Example:
```
GET /api/schools?page=1&size=50
```

---

## Swagger UI

Interactive API documentation available at:
```
http://localhost:8080/api/swagger-ui.html
```

---

## Example Workflow

### 1. Create a School
```bash
curl -X POST http://localhost:8080/api/schools \
  -H "Content-Type: application/json" \
  -d '{"name":"School A","capacity":100}'
```
→ Gets school with ID: 1

### 2. Create Students
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Student 1","schoolId":1}'

curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Student 2","schoolId":1}'
```
→ Gets students with IDs: 1, 2

### 3. Start Async Enrollment
```bash
curl -X POST http://localhost:8080/api/students/enroll \
  -H "Content-Type: application/json" \
  -d '{"studentId":1,"schoolId":1}'
```
→ Gets enrollmentId: "550e8400-e29b-41d4-a716-446655440000"

### 4. Check Enrollment Status
```bash
curl http://localhost:8080/api/students/enrollment/550e8400-e29b-41d4-a716-446655440000/status
```
→ See if the enrollment is still in progress or completed

### 5. View School Details with Students
```bash
curl http://localhost:8080/api/schools/1

# Then get students in that school
curl http://localhost:8080/api/students/school/1
```

