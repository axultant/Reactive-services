CREATE TABLE delivery_product (
                                  id          BIGSERIAL PRIMARY KEY,
                                  event_id    UUID        NOT NULL UNIQUE,
                                  product_id  BIGINT      NOT NULL,
                                  address     VARCHAR(500) NOT NULL,
                                  status      VARCHAR(32) NOT NULL,
                                  created_on  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_delivery_product_product_id ON delivery_product (product_id);
