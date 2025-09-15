-- =====================================================
-- SCRIPT DE BASE DE DATOS LIMPIA PARA MINDBRIDGE
-- =====================================================
-- Este script crea una base de datos limpia con datos de prueba
-- =====================================================

-- Eliminar la base de datos existente
DROP DATABASE IF EXISTS mindbridge_db;

-- Crear la base de datos
CREATE DATABASE mindbridge_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE mindbridge_db;

-- =====================================================
-- TABLAS PRINCIPALES
-- =====================================================

-- Tabla: Tipo_usuario
CREATE TABLE tipo_usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_tipo_usuario VARCHAR(100) NOT NULL UNIQUE,
    descripcion TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: Ciudad
CREATE TABLE ciudad (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_ciudad VARCHAR(100) NOT NULL UNIQUE,
    codigo_postal VARCHAR(10),
    departamento VARCHAR(100),
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: Modalidad
CREATE TABLE modalidad (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_modalidad VARCHAR(100) NOT NULL UNIQUE,
    descripcion TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: Especialidad
CREATE TABLE especialidad (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_especialidad VARCHAR(150) NOT NULL UNIQUE,
    descripcion TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: Otras_condiciones
CREATE TABLE otras_condiciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_otras_con VARCHAR(300) NOT NULL,
    descripcion TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: Psicologo
CREATE TABLE psicologo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_psicologo VARCHAR(200) NOT NULL,
    imagen VARCHAR(300),
    id_ciudad INT,
    id_modalidad INT,
    costo_psicologo DECIMAL(10,2) NOT NULL,
    id_especialidad INT,
    numero_psicologo VARCHAR(20) NOT NULL,
    correo_psicologo VARCHAR(150) NOT NULL,
    id_otras_cond INT,
    tarjeta_psicologo VARCHAR(100) NOT NULL,
    tarjeta_entidad VARCHAR(200) NOT NULL,
    horario_psicologo TEXT NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_ciudad) REFERENCES ciudad(id),
    FOREIGN KEY (id_modalidad) REFERENCES modalidad(id),
    FOREIGN KEY (id_especialidad) REFERENCES especialidad(id),
    FOREIGN KEY (id_otras_cond) REFERENCES otras_condiciones(id)
);

-- Tabla: Usuario
CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario VARCHAR(150) NOT NULL,
    contrasena_usuario VARCHAR(255) NOT NULL,
    id_tipo_usuario INT NOT NULL,
    id_psicologo INT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_tipo_usuario) REFERENCES tipo_usuario(id),
    FOREIGN KEY (id_psicologo) REFERENCES psicologo(id)
);

-- =====================================================
-- INSERTAR DATOS DE PRUEBA
-- =====================================================

-- Insertar tipos de usuario
INSERT INTO tipo_usuario (nombre_tipo_usuario, descripcion) VALUES
('Psicólogo', 'Profesional de la psicología'),
('Paciente', 'Usuario que busca servicios psicológicos'),
('Administrador', 'Administrador del sistema');

-- Insertar ciudades
INSERT INTO ciudad (nombre_ciudad, departamento) VALUES
('Bogotá', 'Cundinamarca'),
('Medellín', 'Antioquia'),
('Cali', 'Valle del Cauca'),
('Barranquilla', 'Atlántico'),
('Cartagena', 'Bolívar'),
('Bucaramanga', 'Santander'),
('Pereira', 'Risaralda'),
('Santa Marta', 'Magdalena');

-- Insertar modalidades
INSERT INTO modalidad (nombre_modalidad, descripcion) VALUES
('Presencial', 'Sesiones en consultorio físico'),
('Virtual', 'Sesiones por videollamada'),
('Híbrido', 'Combinación de presencial y virtual');

-- Insertar especialidades
INSERT INTO especialidad (nombre_especialidad, descripcion) VALUES
('Ansiedad', 'Tratamiento de trastornos de ansiedad'),
('Depresión', 'Tratamiento de trastornos depresivos'),
('Terapia de Pareja', 'Terapia para parejas'),
('Psicología Infantil', 'Atención psicológica para niños'),
('Terapia Familiar', 'Terapia para familias'),
('Neuropsicología', 'Evaluación y tratamiento neuropsicológico'),
('Psicología Clínica', 'Atención clínica general'),
('Psicología Organizacional', 'Psicología del trabajo y organizaciones');

-- Insertar otras condiciones
INSERT INTO otras_condiciones (nombre_otras_con, descripcion) VALUES
('Discapacidad Visual', 'Atención especializada para personas con discapacidad visual'),
('Discapacidad Auditiva', 'Atención especializada para personas con discapacidad auditiva'),
('Discapacidad Motora', 'Atención especializada para personas con discapacidad motora'),
('Discapacidad Cognitiva', 'Atención especializada para personas con discapacidad cognitiva'),
('Otras Discapacidades', 'Atención para otras tipos de discapacidades'),
('Violencia de Género', 'Atención especializada para víctimas de violencia de género'),
('Adicciones', 'Tratamiento especializado para adicciones'),
('Trastornos Alimentarios', 'Tratamiento especializado para trastornos alimentarios');

-- Insertar psicólogos de prueba
INSERT INTO psicologo (nombre_psicologo, imagen, id_ciudad, id_modalidad, costo_psicologo, id_especialidad, numero_psicologo, correo_psicologo, id_otras_cond, tarjeta_psicologo, tarjeta_entidad, horario_psicologo) VALUES
('Dr. Ana María González', 'ana-gonzalez.jpg', 1, 1, 80000.00, 1, '3001234567', 'ana.gonzalez@mindbridge.com', 1, '1234567890', 'Colegio Colombiano de Psicólogos', 'Lunes a Viernes: 8:00 AM - 6:00 PM'),
('Dr. Carlos Rodríguez', 'carlos-rodriguez.jpg', 2, 2, 75000.00, 2, '3002345678', 'carlos.rodriguez@mindbridge.com', 2, '2345678901', 'Colegio Colombiano de Psicólogos', 'Lunes a Jueves: 9:00 AM - 5:00 PM'),
('Dra. María Fernández', 'maria-fernandez.jpg', 1, 3, 90000.00, 3, '3003456789', 'maria.fernandez@mindbridge.com', 3, '3456789012', 'Colegio Colombiano de Psicólogos', 'Martes a Sábado: 7:00 AM - 7:00 PM'),
('Dr. Luis Torres', 'luis-torres.jpg', 3, 1, 85000.00, 4, '3004567890', 'luis.torres@mindbridge.com', 4, '4567890123', 'Colegio Colombiano de Psicólogos', 'Lunes a Viernes: 8:30 AM - 5:30 PM'),
('Dra. Sofía Herrera', 'sofia-herrera.jpg', 2, 2, 70000.00, 5, '3005678901', 'sofia.herrera@mindbridge.com', 5, '5678901234', 'Colegio Colombiano de Psicólogos', 'Lunes a Jueves: 10:00 AM - 6:00 PM'),
('Dr. Miguel Ángel Pérez', 'miguel-perez.jpg', 1, 1, 95000.00, 6, '3006789012', 'miguel.perez@mindbridge.com', 6, '6789012345', 'Colegio Colombiano de Psicólogos', 'Lunes a Viernes: 7:00 AM - 8:00 PM'),
('Dra. Laura Jiménez', 'laura-jimenez.jpg', 4, 3, 80000.00, 7, '3007890123', 'laura.jimenez@mindbridge.com', 7, '7890123456', 'Colegio Colombiano de Psicólogos', 'Lunes a Jueves: 9:00 AM - 6:00 PM'),
('Dr. Andrés Morales', 'andres-morales.jpg', 3, 2, 75000.00, 8, '3008901234', 'andres.morales@mindbridge.com', 8, '8901234567', 'Colegio Colombiano de Psicólogos', 'Lunes a Jueves: 8:00 AM - 5:00 PM'),
('Dra. Carmen Ruiz', 'carmen-ruiz.jpg', 2, 1, 90000.00, 1, '3009012345', 'carmen.ruiz@mindbridge.com', 1, '9012345678', 'Colegio Colombiano de Psicólogos', 'Lunes a Viernes: 8:00 AM - 6:00 PM'),
('Dr. Roberto Silva', 'roberto-silva.jpg', 1, 2, 85000.00, 2, '3010123456', 'roberto.silva@mindbridge.com', 2, '0123456789', 'Colegio Colombiano de Psicólogos', 'Martes a Sábado: 9:00 AM - 7:00 PM'),
('Dra. Patricia Vega', 'patricia-vega.jpg', 5, 3, 80000.00, 3, '3011234567', 'patricia.vega@mindbridge.com', 3, '1234567890', 'Colegio Colombiano de Psicólogos', 'Lunes a Viernes: 8:30 AM - 5:30 PM'),
('Dr. Fernando Castro', 'fernando-castro.jpg', 3, 1, 75000.00, 4, '3012345678', 'fernando.castro@mindbridge.com', 4, '2345678901', 'Colegio Colombiano de Psicólogos', 'Lunes a Jueves: 10:00 AM - 6:00 PM'),
('Dra. Isabel Mendoza', 'isabel-mendoza.jpg', 2, 2, 90000.00, 5, '3013456789', 'isabel.mendoza@mindbridge.com', 5, '3456789012', 'Colegio Colombiano de Psicólogos', 'Lunes a Viernes: 7:00 AM - 8:00 PM'),
('Dr. Gabriel Rojas', 'gabriel-rojas.jpg', 1, 1, 85000.00, 6, '3014567890', 'gabriel.rojas@mindbridge.com', 6, '4567890123', 'Colegio Colombiano de Psicólogos', 'Martes a Viernes: 9:00 AM - 6:00 PM'),
('Dra. Adriana López', 'adriana-lopez.jpg', 4, 3, 80000.00, 7, '3015678901', 'adriana.lopez@mindbridge.com', 7, '5678901234', 'Colegio Colombiano de Psicólogos', 'Lunes a Jueves: 8:00 AM - 5:00 PM');

-- Insertar usuarios de prueba
INSERT INTO usuario (nombre_usuario, contrasena_usuario, id_tipo_usuario, id_psicologo) VALUES
('admin', 'admin123', 3, NULL),
('ana.gonzalez', 'psicologo123', 1, 1),
('carlos.rodriguez', 'psicologo123', 1, 2),
('maria.fernandez', 'psicologo123', 1, 3);

-- =====================================================
-- CONSULTAS DE VERIFICACIÓN
-- =====================================================

-- Verificar datos insertados
SELECT 'Ciudades:' as Tabla, COUNT(*) as Total FROM ciudad
UNION ALL
SELECT 'Modalidades:', COUNT(*) FROM modalidad
UNION ALL
SELECT 'Especialidades:', COUNT(*) FROM especialidad
UNION ALL
SELECT 'Otras Condiciones:', COUNT(*) FROM otras_condiciones
UNION ALL
SELECT 'Psicólogos:', COUNT(*) FROM psicologo
UNION ALL
SELECT 'Usuarios:', COUNT(*) FROM usuario;

-- Mostrar algunos psicólogos
SELECT 
    p.id,
    p.nombre_psicologo,
    c.nombre_ciudad,
    m.nombre_modalidad,
    e.nombre_especialidad,
    p.costo_psicologo
FROM psicologo p
LEFT JOIN ciudad c ON p.id_ciudad = c.id
LEFT JOIN modalidad m ON p.id_modalidad = m.id
LEFT JOIN especialidad e ON p.id_especialidad = e.id
LIMIT 5;