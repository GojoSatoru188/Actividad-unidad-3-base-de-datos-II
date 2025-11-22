-- Crear base de datos
CREATE DATABASE IF NOT EXISTS filmoteca;
USE filmoteca;

-- Crear tabla películas
CREATE TABLE peliculas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    anio INT,
    director VARCHAR(255)
);

-- Insertar películas de prueba
INSERT INTO peliculas (titulo, anio, director) VALUES 
('Matrix', 1999, 'Hermanas Wachowski'),
('Inception', 2010, 'Christopher Nolan'),
('Pulp Fiction', 1994, 'Quentin Tarantino');

-- Ver datos
SELECT * FROM peliculas;