-- Base de datos completa para MindBridge
-- Crear base de datos
CREATE DATABASE IF NOT EXISTS mindbridge_db;
USE mindbridge_db;

-- Tabla ciudad
CREATE TABLE IF NOT EXISTS ciudad (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_ciudad VARCHAR(100) NOT NULL
);

-- Tabla modalidad
CREATE TABLE IF NOT EXISTS modalidad (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_modalidad VARCHAR(100) NOT NULL
);

-- Tabla especialidad
CREATE TABLE IF NOT EXISTS especialidad (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_especialidad VARCHAR(100) NOT NULL
);

-- Tabla otras_condiciones
CREATE TABLE IF NOT EXISTS otras_condiciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_otras_cond VARCHAR(100) NOT NULL
);

-- Tabla psicologo
CREATE TABLE IF NOT EXISTS psicologo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_psicologo VARCHAR(100) NOT NULL,
    numero_psicologo VARCHAR(20),
    correo_psicologo VARCHAR(100),
    horario_psicologo VARCHAR(200),
    costo_psicologo DECIMAL(10,2),
    imagen VARCHAR(255),
    id_ciudad INT,
    id_modalidad INT,
    id_especialidad INT,
    id_otras_cond INT,
    FOREIGN KEY (id_ciudad) REFERENCES ciudad(id),
    FOREIGN KEY (id_modalidad) REFERENCES modalidad(id),
    FOREIGN KEY (id_especialidad) REFERENCES especialidad(id),
    FOREIGN KEY (id_otras_cond) REFERENCES otras_condiciones(id)
);

-- Insertar datos de ciudades
INSERT INTO ciudad (nombre_ciudad) VALUES
('Bogotá'),
('Medellín'),
('Cali'),
('Barranquilla'),
('Cartagena'),
('Bucaramanga'),
('Pereira'),
('Santa Marta');

-- Insertar datos de modalidades
INSERT INTO modalidad (nombre_modalidad) VALUES
('Presencial'),
('Virtual'),
('Híbrida');

-- Insertar datos de especialidades
INSERT INTO especialidad (nombre_especialidad) VALUES
('Ansiedad'),
('Depresión'),
('Terapia de pareja'),
('Terapia familiar'),
('Terapia infantil'),
('Terapia de adolescentes'),
('Terapia de adultos'),
('Terapia de grupo');

-- Insertar datos de otras condiciones
INSERT INTO otras_condiciones (nombre_otras_cond) VALUES
('Discapacidad Visual'),
('Violencia de Género'),
('LGBTQ+'),
('Adicciones'),
('Trastornos Alimentarios'),
('TEPT'),
('Autismo'),
('TDAH');

-- Insertar datos de psicólogos
INSERT INTO psicologo (nombre_psicologo, numero_psicologo, correo_psicologo, horario_psicologo, costo_psicologo, imagen, id_ciudad, id_modalidad, id_especialidad, id_otras_cond) VALUES
('Dr. Ana María García', '3001234567', 'ana.garcia@email.com', 'Lunes a Viernes 8:00-17:00', 80000, 'ana_garcia.jpg', 1, 1, 1, 1),
('Dr. Carlos Rodríguez', '3002345678', 'carlos.rodriguez@email.com', 'Lunes a Viernes 9:00-18:00', 75000, 'carlos_rodriguez.jpg', 1, 2, 2, 2),
('Dra. María López', '3003456789', 'maria.lopez@email.com', 'Lunes a Viernes 10:00-19:00', 85000, 'maria_lopez.jpg', 2, 1, 3, 3),
('Dr. Juan Pérez', '3004567890', 'juan.perez@email.com', 'Lunes a Viernes 8:30-17:30', 70000, 'juan_perez.jpg', 2, 2, 4, 4),
('Dra. Laura Martínez', '3005678901', 'laura.martinez@email.com', 'Lunes a Viernes 9:30-18:30', 90000, 'laura_martinez.jpg', 3, 1, 5, 5),
('Dr. Pedro González', '3006789012', 'pedro.gonzalez@email.com', 'Lunes a Viernes 8:00-17:00', 80000, 'pedro_gonzalez.jpg', 3, 2, 6, 6),
('Dra. Carmen Silva', '3007890123', 'carmen.silva@email.com', 'Lunes a Viernes 10:00-19:00', 75000, 'carmen_silva.jpg', 4, 1, 7, 7),
('Dr. Roberto Díaz', '3008901234', 'roberto.diaz@email.com', 'Lunes a Viernes 9:00-18:00', 85000, 'roberto_diaz.jpg', 4, 2, 8, 8),
('Dra. Patricia Ruiz', '3009012345', 'patricia.ruiz@email.com', 'Lunes a Viernes 8:30-17:30', 70000, 'patricia_ruiz.jpg', 5, 1, 1, 1),
('Dr. Fernando Torres', '3000123456', 'fernando.torres@email.com', 'Lunes a Viernes 9:30-18:30', 90000, 'fernando_torres.jpg', 5, 2, 2, 2),
('Dra. Isabel Vargas', '3001234568', 'isabel.vargas@email.com', 'Lunes a Viernes 8:00-17:00', 80000, 'isabel_vargas.jpg', 6, 1, 3, 3),
('Dr. Miguel Herrera', '3002345679', 'miguel.herrera@email.com', 'Lunes a Viernes 10:00-19:00', 75000, 'miguel_herrera.jpg', 6, 2, 4, 4),
('Dra. Elena Castro', '3003456780', 'elena.castro@email.com', 'Lunes a Viernes 9:00-18:00', 85000, 'elena_castro.jpg', 7, 1, 5, 5),
('Dr. Antonio Morales', '3004567891', 'antonio.morales@email.com', 'Lunes a Viernes 8:30-17:30', 70000, 'antonio_morales.jpg', 7, 2, 6, 6),
('Dra. Rosa Jiménez', '3005678902', 'rosa.jimenez@email.com', 'Lunes a Viernes 9:30-18:30', 90000, 'rosa_jimenez.jpg', 8, 1, 7, 7);
