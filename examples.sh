#!/bin/bash
# Script de pruebas de la API de Gestión de Escuelas
# Uso: bash examples.sh

BASE_URL="http://localhost:8080/api"

echo "=================================================="
echo "API de Gestión de Escuelas - Ejemplos de Uso"
echo "=================================================="
echo ""

# Colores para output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 1. CREAR ESCUELA
echo -e "${YELLOW}1. Crear Escuela${NC}"
echo "POST $BASE_URL/schools"
echo "---"
SCHOOL=$(curl -s -X POST "$BASE_URL/schools" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Colegio San José",
    "capacity": 50
  }')
echo "$SCHOOL" | jq .
SCHOOL_ID=$(echo "$SCHOOL" | jq -r '.id')
echo -e "${GREEN}✓ School ID: $SCHOOL_ID${NC}"
echo ""

# 2. CREAR SEGUNDA ESCUELA
echo -e "${YELLOW}2. Crear Segunda Escuela${NC}"
echo "POST $BASE_URL/schools"
echo "---"
SCHOOL2=$(curl -s -X POST "$BASE_URL/schools" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Colegio María Auxiliadora",
    "capacity": 100
  }')
echo "$SCHOOL2" | jq .
SCHOOL2_ID=$(echo "$SCHOOL2" | jq -r '.id')
echo -e "${GREEN}✓ School ID: $SCHOOL2_ID${NC}"
echo ""

# 3. LISTAR TODAS LAS ESCUELAS
echo -e "${YELLOW}3. Listar todas las Escuelas${NC}"
echo "GET $BASE_URL/schools?page=0&size=20"
echo "---"
curl -s -X GET "$BASE_URL/schools?page=0&size=20" | jq '.content'
echo ""

# 4. BUSCAR ESCUELAS POR NOMBRE
echo -e "${YELLOW}4. Buscar Escuelas por Nombre${NC}"
echo "GET $BASE_URL/schools/search?name=San"
echo "---"
curl -s -X GET "$BASE_URL/schools/search?name=San" | jq '.content'
echo ""

# 5. OBTENER DETALLES DE ESCUELA
echo -e "${YELLOW}5. Obtener Detalles de Escuela${NC}"
echo "GET $BASE_URL/schools/$SCHOOL_ID"
echo "---"
curl -s -X GET "$BASE_URL/schools/$SCHOOL_ID" | jq .
echo ""

# 6. CREAR ESTUDIANTE
echo -e "${YELLOW}6. Crear Estudiante${NC}"
echo "POST $BASE_URL/students"
echo "---"
STUDENT=$(curl -s -X POST "$BASE_URL/students" \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Juan García\",
    \"schoolId\": $SCHOOL_ID
  }")
echo "$STUDENT" | jq .
STUDENT_ID=$(echo "$STUDENT" | jq -r '.id')
echo -e "${GREEN}✓ Student ID: $STUDENT_ID${NC}"
echo ""

# 7. CREAR MÁS ESTUDIANTES
echo -e "${YELLOW}7. Crear Más Estudiantes${NC}"
for i in {2..4}; do
  NAME="Estudiante $i"
  curl -s -X POST "$BASE_URL/students" \
    -H "Content-Type: application/json" \
    -d "{
      \"name\": \"$NAME\",
      \"schoolId\": $SCHOOL_ID
    }" > /dev/null
  echo "✓ Estudiante $i creado"
done
echo ""

# 8. LISTAR TODOS LOS ESTUDIANTES
echo -e "${YELLOW}8. Listar todos los Estudiantes${NC}"
echo "GET $BASE_URL/students?page=0&size=20"
echo "---"
curl -s -X GET "$BASE_URL/students?page=0&size=20" | jq '.content'
echo ""

# 9. OBTENER ESTUDIANTES DE UNA ESCUELA
echo -e "${YELLOW}9. Obtener Estudiantes de una Escuela${NC}"
echo "GET $BASE_URL/students/school/$SCHOOL_ID"
echo "---"
curl -s -X GET "$BASE_URL/students/school/$SCHOOL_ID" | jq '.content'
echo ""

# 10. BUSCAR ESTUDIANTES EN UNA ESCUELA
echo -e "${YELLOW}10. Buscar Estudiantes en una Escuela${NC}"
echo "GET $BASE_URL/students/school/$SCHOOL_ID/search?name=Juan"
echo "---"
curl -s -X GET "$BASE_URL/students/school/$SCHOOL_ID/search?name=Juan" | jq '.content'
echo ""

# 11. INICIAR INSCRIPCIÓN ASINCRÓNICA
echo -e "${YELLOW}11. Iniciar Inscripción Asincrónica${NC}"
echo "POST $BASE_URL/students/enroll"
echo "---"
ENROLLMENT=$(curl -s -X POST "$BASE_URL/students/enroll" \
  -H "Content-Type: application/json" \
  -d "{
    \"studentId\": $STUDENT_ID,
    \"schoolId\": $SCHOOL2_ID
  }")
echo "$ENROLLMENT" | jq .
ENROLLMENT_ID=$(echo "$ENROLLMENT" | jq -r '.enrollmentId')
echo -e "${GREEN}✓ Enrollment ID: $ENROLLMENT_ID${NC}"
echo ""

# 12. VERIFICAR ESTADO DE INSCRIPCIÓN (PENDIENTE)
echo -e "${YELLOW}12. Verificar Estado de Inscripción (PENDIENTE)${NC}"
echo "GET $BASE_URL/students/enrollment/$ENROLLMENT_ID/status"
echo "---"
curl -s -X GET "$BASE_URL/students/enrollment/$ENROLLMENT_ID/status" | jq .
echo ""

# 13. ESPERAR A QUE SE COMPLETE LA INSCRIPCIÓN
echo -e "${YELLOW}13. Esperando a que se complete la inscripción (máx 12 segundos)...${NC}"
for i in {1..6}; do
  sleep 2
  STATUS=$(curl -s -X GET "$BASE_URL/students/enrollment/$ENROLLMENT_ID/status" | jq -r '.status')
  if [ "$STATUS" = "SUCCESS" ] || [ "$STATUS" = "FAILED" ]; then
    echo -e "${GREEN}✓ Inscripción completada: $STATUS${NC}"
    break
  else
    echo "  Intento $i: Aún en progreso..."
  fi
done
echo ""

# 14. VERIFICAR ESTADO FINAL
echo -e "${YELLOW}14. Verificar Estado Final de Inscripción${NC}"
echo "GET $BASE_URL/students/enrollment/$ENROLLMENT_ID/status"
echo "---"
curl -s -X GET "$BASE_URL/students/enrollment/$ENROLLMENT_ID/status" | jq .
echo ""

# 15. ACTUALIZAR ESCUELA
echo -e "${YELLOW}15. Actualizar Escuela${NC}"
echo "PUT $BASE_URL/schools/$SCHOOL_ID"
echo "---"
curl -s -X PUT "$BASE_URL/schools/$SCHOOL_ID" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Colegio San José - Campus Principal",
    "capacity": 75
  }' | jq .
echo ""

# 16. ACTUALIZAR ESTUDIANTE
echo -e "${YELLOW}16. Actualizar Estudiante${NC}"
echo "PUT $BASE_URL/students/$STUDENT_ID"
echo "---"
curl -s -X PUT "$BASE_URL/students/$STUDENT_ID" \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Juan García Pérez\",
    \"schoolId\": $SCHOOL2_ID
  }" | jq .
echo ""

# 17. INTENTAR CREAR ESCUELA CON NOMBRE DUPLICADO (DEBE DAR ERROR)
echo -e "${YELLOW}17. Intentar Crear Escuela con Nombre Duplicado (Error Esperado)${NC}"
echo "POST $BASE_URL/schools"
echo "---"
ERROR=$(curl -s -X POST "$BASE_URL/schools" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Colegio San José - Campus Principal",
    "capacity": 50
  }')
echo "$ERROR" | jq .
echo -e "${RED}✓ Error esperado (409 Conflict)${NC}"
echo ""

# 18. OBTENER ESTUDIANTE POR ID
echo -e "${YELLOW}18. Obtener Estudiante por ID${NC}"
echo "GET $BASE_URL/students/$STUDENT_ID"
echo "---"
curl -s -X GET "$BASE_URL/students/$STUDENT_ID" | jq .
echo ""

# 19. OBTENER ESCUELA ACTUALIZADA
echo -e "${YELLOW}19. Obtener Escuela Actualizada${NC}"
echo "GET $BASE_URL/schools/$SCHOOL_ID"
echo "---"
curl -s -X GET "$BASE_URL/schools/$SCHOOL_ID" | jq .
echo ""

# 20. ELIMINAR ESTUDIANTE
echo -e "${YELLOW}20. Eliminar Estudiante${NC}"
echo "DELETE $BASE_URL/students/$STUDENT_ID"
echo "---"
curl -s -X DELETE "$BASE_URL/students/$STUDENT_ID" -w "HTTP Status: %{http_code}\n"
echo ""

# 21. VERIFICAR QUE ESTUDIANTE FUE ELIMINADO (DEBE DAR ERROR)
echo -e "${YELLOW}21. Verificar que Estudiante fue Eliminado (Error Esperado)${NC}"
echo "GET $BASE_URL/students/$STUDENT_ID"
echo "---"
curl -s -X GET "$BASE_URL/students/$STUDENT_ID" | jq .
echo ""

# 22. ELIMINAR ESCUELA
echo -e "${YELLOW}22. Eliminar Escuela${NC}"
echo "DELETE $BASE_URL/schools/$SCHOOL_ID"
echo "---"
curl -s -X DELETE "$BASE_URL/schools/$SCHOOL_ID" -w "HTTP Status: %{http_code}\n"
echo ""

# 23. LISTAR ESCUELAS FINALES
echo -e "${YELLOW}23. Listar Escuelas Finales${NC}"
echo "GET $BASE_URL/schools"
echo "---"
curl -s -X GET "$BASE_URL/schools" | jq '.content'
echo ""

echo "=================================================="
echo -e "${GREEN}✓ Pruebas completadas exitosamente${NC}"
echo "=================================================="
echo ""
echo "Nota: Este script asume que la API está ejecutándose en $BASE_URL"
echo "Para ejecutar este script, necesitas tener instalado 'curl' y 'jq'"
echo ""

