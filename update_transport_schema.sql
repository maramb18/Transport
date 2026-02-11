-- Add image URL and characteristics to transport table
ALTER TABLE transport 
ADD COLUMN IF NOT EXISTS imageUrl VARCHAR(500),
ADD COLUMN IF NOT EXISTS description TEXT,
ADD COLUMN IF NOT EXISTS prix DECIMAL(10,2);

-- Update existing transports with sample data
UPDATE transport SET 
    imageUrl = 'https://via.placeholder.com/300x200/667eea/ffffff?text=Bus',
    description = 'Confortable et climatisé',
    prix = 25.00
WHERE type = 'Bus' AND imageUrl IS NULL;

UPDATE transport SET 
    imageUrl = 'https://via.placeholder.com/300x200/f39c12/ffffff?text=Taxi',
    description = 'Rapide et pratique',
    prix = 15.00
WHERE type = 'Taxi' AND imageUrl IS NULL;

UPDATE transport SET 
    imageUrl = 'https://via.placeholder.com/300x200/e74c3c/ffffff?text=Voiture',
    description = 'Économique',
    prix = 20.00
WHERE type = 'Voiture' AND imageUrl IS NULL;
