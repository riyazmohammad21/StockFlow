BEGIN;

-- Reserve 20 laptops at Windsor Store.
UPDATE stock s
SET reserved = reserved + 20
FROM products p, locations l
WHERE s.product_id = p.id
  AND s.location_id = l.id
  AND p.sku = 'EL-001'
  AND l.name = 'Windsor Store'
  AND s.on_hand - s.reserved >= 20
RETURNING s.on_hand, s.reserved,
          s.on_hand - s.reserved AS available;

-- Attempt to reserve another 90 laptops.
UPDATE stock s
SET reserved = reserved + 90
FROM products p, locations l
WHERE s.product_id = p.id
  AND s.location_id = l.id
  AND p.sku = 'EL-001'
  AND l.name = 'Windsor Store'
  AND s.on_hand - s.reserved >= 90
RETURNING s.on_hand, s.reserved,
          s.on_hand - s.reserved AS available;

ROLLBACK;