-- ================================================
-- Database Restructuring: 2-Level Architecture
-- ================================================

USE transport;

-- ================================================
-- 1. CREATE NEW TABLES
-- ================================================

-- Table: transport_type (Types de transport)
CREATE TABLE IF NOT EXISTS transport_type (
    idType INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    icone VARCHAR(50),
    prixDepart DECIMAL(10,2) DEFAULT 0
);

-- Table: bus (Véhicules bus)
CREATE TABLE IF NOT EXISTS bus (
    idBus INT PRIMARY KEY AUTO_INCREMENT,
    compagnie VARCHAR(100) NOT NULL,
    numero VARCHAR(50) NOT NULL,
    capacite INT NOT NULL,
    imageUrl VARCHAR(500),
    description TEXT,
    prix DECIMAL(10,2) DEFAULT 0,
    disponible BOOLEAN DEFAULT TRUE,
    UNIQUE KEY unique_bus (compagnie, numero)
);

-- Table: taxi (Véhicules taxi)
CREATE TABLE IF NOT EXISTS taxi (
    idTaxi INT PRIMARY KEY AUTO_INCREMENT,
    compagnie VARCHAR(100) NOT NULL,
    numero VARCHAR(50) NOT NULL,
    capacite INT NOT NULL,
    imageUrl VARCHAR(500),
    description TEXT,
    prix DECIMAL(10,2) DEFAULT 0,
    disponible BOOLEAN DEFAULT TRUE,
    UNIQUE KEY unique_taxi (compagnie, numero)
);

-- Table: voiture (Véhicules voiture)
CREATE TABLE IF NOT EXISTS voiture (
    idVoiture INT PRIMARY KEY AUTO_INCREMENT,
    compagnie VARCHAR(100) NOT NULL,
    numero VARCHAR(50) NOT NULL,
    capacite INT NOT NULL,
    imageUrl VARCHAR(500),
    description TEXT,
    prix DECIMAL(10,2) DEFAULT 0,
    disponible BOOLEAN DEFAULT TRUE,
    UNIQUE KEY unique_voiture (compagnie, numero)
);

-- ================================================
-- 2. UPDATE RESERVATION TABLE
-- ================================================

-- First, drop the foreign key constraint if it exists
SET @constraint_name = (SELECT CONSTRAINT_NAME 
                        FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE 
                        WHERE TABLE_SCHEMA = 'transport' 
                        AND TABLE_NAME = 'reservation' 
                        AND COLUMN_NAME = 'idTransport' 
                        AND REFERENCED_TABLE_NAME IS NOT NULL
                        LIMIT 1);

SET @drop_fk = IF(@constraint_name IS NOT NULL, 
                  CONCAT('ALTER TABLE reservation DROP FOREIGN KEY ', @constraint_name), 
                  'SELECT 1');

PREPARE stmt FROM @drop_fk;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Add new columns to reservation table
ALTER TABLE reservation 
ADD COLUMN IF NOT EXISTS typeTransport VARCHAR(50),
ADD COLUMN IF NOT EXISTS idVehicule INT;

-- ================================================
-- 3. INSERT DEFAULT TRANSPORT TYPES
-- ================================================

INSERT INTO transport_type (nom, description, icone, prixDepart) VALUES
('Bus', 'Voyages confortables, grande capacité', '🚌', 25.00),
('Taxi', 'Rapide et pratique, service personnalisé', '🚕', 15.00),
('Voiture', 'Économique et flexible, location disponible', '🚗', 20.00)
ON DUPLICATE KEY UPDATE description=VALUES(description);

-- ================================================
-- 4. INSERT SAMPLE VEHICLES
-- ================================================

-- Sample buses
INSERT INTO bus (compagnie, numero, capacite, imageUrl, description, prix) VALUES
('SNTRI', 'BUS001', 50, 'https://via.placeholder.com/300x180/667eea/ffffff?text=Bus+SNTRI', 'Bus climatisé, sièges confortables, wifi gratuit', 25.00),
('TunisTransport', 'BUS002', 45, 'https://via.placeholder.com/300x180/667eea/ffffff?text=Bus+TT', 'Moderne, écran vidéo, grande soute', 28.00),
('Confort Express', 'BUS003', 55, 'https://via.placeholder.com/300x180/667eea/ffffff?text=Bus+Confort', 'Luxe, inclinable, service à bord', 35.00)
ON DUPLICATE KEY UPDATE imageUrl=VALUES(imageUrl);

-- Sample taxis
INSERT INTO taxi (compagnie, numero, capacite, imageUrl, description, prix) VALUES
('Taxi Tunis', 'TX001', 4, 'https://via.placeholder.com/300x180/f39c12/ffffff?text=Taxi+Tunis', 'Véhicule récent, climatisé, chauffeur expérimenté', 15.00),
('Taxi Rapide', 'TX002', 4, 'https://via.placeholder.com/300x180/f39c12/ffffff?text=Taxi+Rapide', 'Service 24/7, paiement carte', 18.00),
('Taxi Prestige', 'TX003', 4, 'https://via.placeholder.com/300x180/f39c12/ffffff?text=Taxi+Prestige', 'Véhicule haut de gamme, eau offerte', 22.00)
ON DUPLICATE KEY UPDATE imageUrl=VALUES(imageUrl);

-- Sample voitures
INSERT INTO voiture (compagnie, numero, capacite, imageUrl, description, prix) VALUES
('Location Auto', 'CAR001', 5, 'https://via.placeholder.com/300x180/e74c3c/ffffff?text=Voiture+Eco', 'Économique, faible consommation, assurance incluse', 20.00),
('RentCar Plus', 'CAR002', 5, 'https://via.placeholder.com/300x180/e74c3c/ffffff?text=Voiture+Std', 'Berline confortable, GPS inclus', 25.00),
('Prestige Car', 'CAR003', 5, 'https://via.placeholder.com/300x180/e74c3c/ffffff?text=Voiture+Lux', 'Luxe, cuir, système audio premium', 40.00)
ON DUPLICATE KEY UPDATE imageUrl=VALUES(imageUrl);

-- ================================================
-- 5. MIGRATE EXISTING DATA (if transport table exists)
-- ================================================

-- This will be run only if old transport table exists
INSERT INTO bus (compagnie, numero, capacite, imageUrl, description, prix)
SELECT compagnie, numero, capacite, 
       COALESCE(imageUrl, 'https://via.placeholder.com/300x180/667eea/ffffff?text=Bus'),
       COALESCE(description, 'Véhicule confortable'),
       COALESCE(prix, 25.00)
FROM transport 
WHERE type = 'Bus'
ON DUPLICATE KEY UPDATE 
    imageUrl=VALUES(imageUrl), 
    description=VALUES(description), 
    prix=VALUES(prix);

INSERT INTO taxi (compagnie, numero, capacite, imageUrl, description, prix)
SELECT compagnie, numero, capacite, 
       COALESCE(imageUrl, 'https://via.placeholder.com/300x180/f39c12/ffffff?text=Taxi'),
       COALESCE(description, 'Service rapide'),
       COALESCE(prix, 15.00)
FROM transport 
WHERE type = 'Taxi'
ON DUPLICATE KEY UPDATE 
    imageUrl=VALUES(imageUrl), 
    description=VALUES(description), 
    prix=VALUES(prix);

INSERT INTO voiture (compagnie, numero, capacite, imageUrl, description, prix)
SELECT compagnie, numero, capacite, 
       COALESCE(imageUrl, 'https://via.placeholder.com/300x180/e74c3c/ffffff?text=Voiture'),
       COALESCE(description, 'Location économique'),
       COALESCE(prix, 20.00)
FROM transport 
WHERE type = 'Voiture'
ON DUPLICATE KEY UPDATE 
    imageUrl=VALUES(imageUrl), 
    description=VALUES(description), 
    prix=VALUES(prix);

-- ================================================
-- DONE!
-- ================================================
-- You can now drop the old transport table if migration is successful:
-- DROP TABLE IF EXISTS transport;
