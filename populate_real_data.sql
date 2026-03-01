-- Clear existing vehicles
DELETE FROM vehicule;

-- Reset auto-increment
ALTER TABLE vehicule AUTO_INCREMENT = 1;

-- BUS (SNTRI and SRTs)
INSERT INTO vehicule (type, compagnie, numero, capacite, prix, disponible, image, ville) VALUES 
('Bus', 'SNTRI', '2345 SNT 71', 50, 15.500, 1, 'bus.png', 'Tunis'),
('Bus', 'SRT Monastir', '124 MON 71', 45, 4.200, 1, 'bus.png', 'Monastir'),
('Bus', 'SRT Kasserine', '987 KAS 71', 50, 18.300, 1, 'bus.png', 'Kasserine'),
('Bus', 'SRT Béja', '555 BEJ 71', 48, 8.500, 1, 'bus.png', 'Béja');

-- TAXI (Individual and Collective)
INSERT INTO vehicule (type, compagnie, numero, capacite, prix, disponible, image, ville) VALUES 
('Taxi', 'Taxi Individuel', 'T-TUN 9988', 4, 12.000, 1, 'taxi.png', 'Tunis'),
('Taxi', 'Taxi Collectif Bizerte', 'C-BIZ 123', 8, 5.500, 1, 'taxi.png', 'Bizerte'),
('Taxi', 'Taxi Collectif Hammamet', 'C-HAM 456', 8, 6.800, 1, 'taxi.png', 'Hammamet'),
('Taxi', 'Taxi Individuel VIP', 'T-TUN 1122', 4, 35.000, 1, 'taxi.png', 'Tunis');

-- VOITURE (Rental agencies)
INSERT INTO vehicule (type, compagnie, numero, capacite, prix, disponible, image, ville) VALUES 
('Voiture', 'Avis Rent-a-car', 'VW Golf 8', 5, 125.000, 1, 'voiture.png', 'Tunis'),
('Voiture', 'Hertz Tunisia', 'Renault Clio 5', 5, 95.000, 1, 'voiture.png', 'Sousse'),
('Voiture', 'Europcar', 'Hyundai i20', 5, 85.000, 1, 'voiture.png', 'Tunis'),
('Voiture', 'Budget Rental', 'Kia Picanto', 4, 75.000, 1, 'voiture.png', 'Sfax');
