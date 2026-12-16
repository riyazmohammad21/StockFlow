CREATE TABLE sales_orders (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    customer VARCHAR(120) NOT NULL,
    location_id BIGINT NOT NULL REFERENCES locations(id),
    status VARCHAR(20) NOT NULL DEFAULT 'RESERVED'
        CHECK (status IN ('RESERVED', 'FULFILLED', 'CANCELLED')),
    total DECIMAL(14,2) NOT NULL CHECK (total >= 0),
    created_at TIMESTAMP WITH TIME ZONE
        NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE order_lines (
    order_id BIGINT NOT NULL REFERENCES sales_orders(id),
    product_id BIGINT NOT NULL REFERENCES products(id),
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price DECIMAL(12,2) NOT NULL CHECK (unit_price >= 0),
    PRIMARY KEY (order_id, product_id)
);

CREATE TABLE stock_movements (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES products(id),
    location_id BIGINT NOT NULL REFERENCES locations(id),
    order_id BIGINT REFERENCES sales_orders(id),
    kind VARCHAR(20) NOT NULL
        CHECK (kind IN (
            'ADJUSTMENT',
            'RESERVATION',
            'FULFILLMENT',
            'RELEASE'
        )),
    on_hand_delta INT NOT NULL,
    reserved_delta INT NOT NULL,
    note VARCHAR(200) NOT NULL,
    actor VARCHAR(100) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE
        NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_orders_created
ON sales_orders(created_at);

CREATE INDEX idx_orders_location
ON sales_orders(location_id);

CREATE INDEX idx_movements_created
ON stock_movements(created_at);