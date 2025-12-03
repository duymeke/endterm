CREATE TABLE seller_t (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255),
                          number VARCHAR(255)
);

CREATE TABLE category_t (
                            id BIGSERIAL PRIMARY KEY,
                            name VARCHAR(255)
);

CREATE TABLE product_t (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(255),
                           description TEXT,
                           seller_id BIGINT REFERENCES seller_t(id) ON DELETE CASCADE
);

CREATE TABLE product_t_categories (
                                      product_entity_id BIGINT NOT NULL REFERENCES product_t(id) ON DELETE CASCADE,
                                      categories_id BIGINT NOT NULL REFERENCES category_t(id) ON DELETE CASCADE,
                                      PRIMARY KEY (product_entity_id, categories_id)
);
