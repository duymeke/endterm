INSERT INTO seller_t (name, number) VALUES
                                        ('TechStore', '7701'),
                                        ('GadgetMarket', '7702'),
                                        ('HomeElectro', '7703');

INSERT INTO category_t (name) VALUES
                                  ('Smartphones'),
                                  ('Laptops'),
                                  ('Accessories'),
                                  ('Home Appliances');

INSERT INTO product_t (name, description, seller_id) VALUES
                                                         ('iPhone 15', 'Latest Apple smartphone', 1),
                                                         ('MacBook Air M3', 'Lightweight laptop', 1),
                                                         ('Samsung Galaxy S24', 'Flagship Android phone', 2),
                                                         ('Gaming Mouse G502', 'High precision gaming mouse', 3);

INSERT INTO product_t_categories (product_entity_id, categories_id) VALUES
                                                                        (1, 1),
                                                                        (2, 2),
                                                                        (3, 1),
                                                                        (4, 3);
