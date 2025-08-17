-- Script para inicializar la base de datos ForoHub
CREATE DATABASE IF NOT EXISTS foro_db;
USE foro_db;

-- Las tablas se crearán automáticamente con JPA/Hibernate
-- Este script es solo para referencia y creación manual de la BD si es necesario

-- Ejemplo de usuario administrador (la contraseña debe ser hasheada)
-- INSERT INTO usuarios (nombre, email, contrasena, rol) 
-- VALUES ('Admin', 'admin@forohub.com', '$2a$10$...', 'ADMIN');
