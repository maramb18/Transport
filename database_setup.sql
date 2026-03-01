-- Database setup for Transport Reservation System
-- Run this SQL in your MySQL database 'transport'

-- Create User table
CREATE TABLE IF NOT EXISTS user (
    idUser INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Note: The 'vehicule' table is assumed to exist with the following structure:
-- CREATE TABLE IF NOT EXISTS vehicule (
--     idVehicule INT PRIMARY KEY AUTO_INCREMENT,
--     type VARCHAR(50),
--     compagnie VARCHAR(100),
--     numero VARCHAR(20),
--     capacite INT,
--     prix DOUBLE,
--     disponible BOOLEAN,
--     image VARCHAR(255),
--     latitude DOUBLE,
--     longitude DOUBLE,
--     ville VARCHAR(100) -- Added
-- );

-- Create Reservation table
CREATE TABLE IF NOT EXISTS reservation (
    idReservation INT PRIMARY KEY AUTO_INCREMENT,
    idUser INT NOT NULL,
    idTransport INT NOT NULL,
    dateReservation DATETIME DEFAULT CURRENT_TIMESTAMP,
    statut VARCHAR(20) DEFAULT 'CONFIRMED',
    FOREIGN KEY (idUser) REFERENCES user(idUser),
    FOREIGN KEY (idTransport) REFERENCES transport(idTransport)
);

-- Insert default users (user and admin)
INSERT INTO user (username, password, role) VALUES 
('user', 'user123', 'USER'),
('admin', 'admin123', 'ADMIN')
ON DUPLICATE KEY UPDATE username=username;
