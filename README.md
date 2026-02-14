# Insurance Policy Service v1

Servicio reactivo de gestión de pólizas de seguros construido con **Spring Boot WebFlux**, **R2DBC** y **H2 Database**.

## Descripción General

Este servicio gestiona el ciclo de vida completo de las pólizas de seguros:
- ✅ **Crear pólizas** - Validación de fechas y generación de números únicos
- ✅ **Consultar pólizas** - Por número o por cliente
- ✅ **Cancelar pólizas** - Con validación de estado activo
- ✅ **Manejo de errores** - Excepciones personalizadas y respuestas consistentes

**Stack Tecnológico:**
- Java 17
- Spring Boot 3.5.10
- WebFlux (Reactive)
- R2DBC (Reactive Database Connectivity)
- H2 Database (En memoria)
- JUnit 5 + Mockito

---

## Cómo Probar el Flujo

#### 1. Crear una Póliza
```
bash
curl -X POST http://localhost:8080/api/v1/policies \
-H "Content-Type: application/json" \
-d '{
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01"
}'
```
**Respuesta (201 Created):**
```
json
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": true
}
```
#### 2. Obtener Póliza por Número
```
bash
curl http://localhost:8080/api/v1/policies/POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6
```
**Respuesta (200 OK):**
```
json
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": true
}
```
#### 3. Obtener Pólizas por Cliente
```
bash
curl http://localhost:8080/api/v1/policies/customer/12345678
```
**Respuesta (200 OK):**
```
json
[
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": true
}
]
```
#### 4. Cancelar una Póliza
```
bash
curl -X PUT http://localhost:8080/api/v1/policies/POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6/cancel
```
**Respuesta (200 OK):**
```
json
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": false
}
```
---

## Endpoints

### 1. Crear Póliza
```

POST /api/v1/policies
Content-Type: application/json

Request:
{
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01"
}

Response: 201 Created
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": true
}
```
**Validaciones:**
- `customerDocument`: No puede estar vacío
- `type`: No puede estar vacío
- `coverageAmount`: Debe ser un número positivo
- `premium`: Debe ser un número positivo
- `startDate`: Debe ser anterior a endDate
- `endDate`: Debe ser posterior a startDate

---

### 2. Obtener Póliza por Número
```

GET /api/v1/policies/{policyNumber}

Response: 200 OK
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": true
}
```
---

### 3. Obtener Pólizas por Cliente
```

GET /api/v1/policies/customer/{document}

Response: 200 OK
[
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": true
}
]
```
---

### 4. Cancelar Póliza
```

PUT /api/v1/policies/{policyNumber}/cancel

Response: 200 OK
{
"id": 1,
"policyNumber": "POL-a1b2c3d4-e5f6-47g8-h9i0-j1k2l3m4n5o6",
"customerDocument": "12345678",
"type": "AUTO",
"coverageAmount": 10000.00,
"premium": 100.00,
"startDate": "2025-01-01",
"endDate": "2026-01-01",
"active": false
}
```
**Validaciones:**
- La póliza debe existir
- La póliza debe estar activa

---

## Códigos de Error y Respuestas

### 404 Not Found
```
json
{
"timestamp": 1707924543210,
"status": 404,
"error": "Not Found",
"message": "Policy not found with number: POL-INVALID",
"path": "/api/v1/policies/POL-INVALID"
}
```
**Cuándo ocurre:**
- Póliza no encontrada
- Cliente sin pólizas

### 400 Bad Request
```
json
{
"timestamp": 1707924543210,
"status": 400,
"error": "Bad Request",
"message": "Start date must be before end date",
"path": "/api/v1/policies"
}
```
**Cuándo ocurre:**
- Fecha de inicio es posterior o igual a la fecha de fin
- Validación de input fallida (campos requeridos vacíos)
- Valores inválidos (negativos en montos)

### 500 Internal Server Error
```
json
{
"timestamp": 1707924543210,
"status": 500,
"error": "Internal Server Error",
"message": "Policy already canceled: POL-a1b2c3d4",
"path": "/api/v1/policies/POL-a1b2c3d4/cancel"
}
```
**Cuándo ocurre:**
- Intentar cancelar una póliza ya cancelada
- Error en la validación de fechas

