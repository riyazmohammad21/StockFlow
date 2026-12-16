INSERT INTO products (sku, name, category, price, reorder_level)
VALUES
    ('EL-001', 'Laptop', 'Electronics', 899.99, 10),
    ('EL-002', 'Wireless Mouse', 'Electronics', 29.99, 15),
    ('GR-001', 'Coffee', 'Grocery', 14.99, 20)
ON CONFLICT (sku) DO NOTHING;

INSERT INTO locations (name)
VALUES
    ('Windsor Store'),
    ('Toronto Warehouse')
ON CONFLICT (name) DO NOTHING;

INSERT INTO stock (product_id, location_id, on_hand)
SELECT p.id, l.id, v.quantity
FROM (
    VALUES
        ('EL-001', 'Windsor Store', 100),
        ('EL-002', 'Windsor Store', 50),
        ('GR-001', 'Windsor Store', 12),
        ('EL-001', 'Toronto Warehouse', 200),
        ('EL-002', 'Toronto Warehouse', 150),
        ('GR-001', 'Toronto Warehouse', 80)
) AS v(sku, location_name, quantity)
JOIN products p ON p.sku = v.sku
JOIN locations l ON l.name = v.location_name
ON CONFLICT (product_id, location_id) DO NOTHING;