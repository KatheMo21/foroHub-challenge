# ForoHub API REST

API REST para un foro donde los usuarios pueden crear, listar, actualizar y eliminar tópicos de discusión.

## 🚀 Tecnologías

- **Java 24**
- **Spring Boot 3.5.4**
- **Spring Security** (JWT)
- **Spring Data JPA**
- **MySQL**
- **Maven**

## 📋 Endpoints

### Autenticación

#### POST `/auth/registro`
Registra un nuevo usuario.
```json
{
  "nombre": "Juan Pérez",
  "email": "juan@email.com",
  "contrasena": "123456"
}
```

#### POST `/auth/login`
Inicia sesión y obtiene el token JWT.
```json
{
  "email": "juan@email.com",
  "contrasena": "123456"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tipo": "Bearer",
  "expiracion": 3600000
}
```

### Temas (Requieren autenticación)

#### GET `/temas`
Lista todos los temas (paginado).
- **Parámetros:** `page`, `size`, `sort`

#### GET `/temas/{id}`
Obtiene un tema específico.

#### POST `/temas`
Crea un nuevo tema (requiere token Bearer).
```json
{
  "titulo": "Problema con Spring Security",
  "mensaje": "Tengo una duda sobre la configuración...",
  "curso": "Spring Framework"
}
```

#### PUT `/temas/{id}`
Actualiza un tema (solo el propietario).
```json
{
  "titulo": "Título actualizado",
  "mensaje": "Mensaje actualizado",
  "curso": "Curso actualizado"
}
```

#### DELETE `/temas/{id}`
Elimina un tema (solo el propietario).

## 🔧 Configuración

1. **Base de datos MySQL:**
   ```sql
   CREATE DATABASE foro_db;
   ```

2. **Variables de entorno (opcional):**
   ```
   JWT_SECRET=tu-clave-secreta-jwt
   ```

3. **Ejecutar aplicación:**
   ```bash
   mvn spring-boot:run
   ```

## 🧪 Pruebas con Insomnia

1. **Registrar usuario:** POST `http://localhost:8080/auth/registro`
2. **Hacer login:** POST `http://localhost:8080/auth/login`
3. **Copiar token** de la respuesta
4. **Crear tema:** POST `http://localhost:8080/temas` con header:
   ```
   Authorization: Bearer {tu-token}
   ```

## 📊 Códigos de Estado HTTP

- **200 OK:** Operación exitosa
- **201 Created:** Recurso creado
- **400 Bad Request:** Datos inválidos
- **401 Unauthorized:** No autenticado
- **403 Forbidden:** Sin permisos
- **404 Not Found:** Recurso no encontrado
- **500 Internal Server Error:** Error del servidor
