-- Create unified vehicule table
CREATE TABLE IF NOT EXISTS vehicule (
    idVehicule INT PRIMARY KEY AUTO_INCREMENT,
    type VARCHAR(50) NOT NULL,
    compagnie VARCHAR(100) NOT NULL,
    numero VARCHAR(50) NOT NULL,
    capacite INT NOT NULL,
    prix DECIMAL(10,2) DEFAULT 0,
    disponible BOOLEAN DEFAULT TRUE,
    image VARCHAR(255),
    latitude DOUBLE DEFAULT 36.8065,
    longitude DOUBLE DEFAULT 10.1815,
    ville VARCHAR(100),
    UNIQUE KEY unique_vehicule (compagnie, numero)
);

-- Migrate data from specific tables if they exist
INSERT IGNORE INTO vehicule (type, compagnie, numero, capacite, prix, disponible)
SELECT 'Bus', compagnie, numero, capacite, prix, disponible FROM bus;

INSERT IGNORE INTO vehicule (type, compagnie, numero, capacite, prix, disponible)
SELECT 'Taxi', compagnie, numero, capacite, prix, disponible FROM taxi;

INSERT IGNORE INTO vehicule (type, compagnie, numero, capacite, prix, disponible)
SELECT 'Voiture', compagnie, numero, capacite, prix, disponible FROM voiture;
