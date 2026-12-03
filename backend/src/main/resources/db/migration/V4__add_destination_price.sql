-- Destination module: every destination gets a price per person per night.
ALTER TABLE destinations
    ADD COLUMN price_per_night DECIMAL(10, 2) NOT NULL DEFAULT 2500.00 AFTER image_url;

UPDATE destinations SET price_per_night = 3200.00 WHERE slug = 'darjeeling';
UPDATE destinations SET price_per_night = 4500.00 WHERE slug = 'goa';
UPDATE destinations SET price_per_night = 3800.00 WHERE slug = 'jaipur';
UPDATE destinations SET price_per_night = 3500.00 WHERE slug = 'munnar';
