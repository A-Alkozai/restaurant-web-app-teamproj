DROP TABLE IF EXISTS base_item CASCADE;
DROP TABLE IF EXISTS allergen CASCADE;
DROP TABLE IF EXISTS dietary CASCADE;
DROP TABLE IF EXISTS orders CASCADE;
DROP TABLE IF EXISTS order_items CASCADE;
DROP TABLE IF EXISTS customer CASCADE;
DROP TABLE IF EXISTS customer_allergies CASCADE;
DROP TABLE IF EXISTS customer_dietary CASCADE;
DROP TABLE IF EXISTS customer_orders CASCADE;
DROP SEQUENCE IF EXISTS order_id_seq;

CREATE SEQUENCE order_id_seq;

CREATE TABLE base_item(
  id SERIAL PRIMARY KEY,
  name VARCHAR(100),
  description VARCHAR(255),
  price DECIMAL(10, 2),
  image_url VARCHAR(255),
  calories INT,
  protein INT,
  carbs INT,
  fat INT,
  category VARCHAR(30),
  CHECK (category IN ('STARTER', 'MAIN', 'SECONDARY', 'SIDE', 'DESSERT'))
);

CREATE TABLE allergen(
  baseitem_id INT,
  allergy VARCHAR(30),
  PRIMARY KEY (baseitem_id, allergy),
  FOREIGN KEY (baseitem_id) REFERENCES base_item(id),
  CHECK (allergy in ('MILK', 'EGGS', 'FISH', 'SHELLFISH', 'TREE_NUTS', 'PEANUTS', 'WHEAT', 'SOYBEANS'))
);

CREATE TABLE dietary(
  baseitem_id INT,
  dietary VARCHAR(30),
  PRIMARY KEY (baseitem_id, dietary),
  FOREIGN KEY (baseitem_id) REFERENCES base_item(id),
  CHECK (dietary IN ('HALAL', 'VEGAN', 'VEGETARIAN', 'GLUTENFREE'))
);

CREATE TABLE customer (
    id INT PRIMARY KEY,
    table_id INT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20)
);

CREATE TABLE customer_allergies (
    customer_id INT,
    allergies VARCHAR(30),
    PRIMARY KEY (customer_id, allergies),
    FOREIGN KEY (customer_id) REFERENCES customer(id),
    CHECK (allergies IN ('MILK', 'EGGS', 'FISH', 'SHELLFISH', 'TREE_NUTS', 'PEANUTS', 'WHEAT', 'SOYBEANS'))
);

CREATE TABLE customer_dietary (
    customer_id INT,
    dietary VARCHAR(30),
    PRIMARY KEY (customer_id, dietary),
    FOREIGN KEY (customer_id) REFERENCES customer(id),
    CHECK (dietary IN ('HALAL', 'VEGAN', 'VEGETARIAN', 'GLUTENFREE'))
);

CREATE TABLE customer_orders (
    customer_id INT,
    orders INT,
    PRIMARY KEY (customer_id, orders),
    FOREIGN KEY (customer_id) REFERENCES customer(id)
);

CREATE TABLE orders (
  id INTEGER DEFAULT nextval('order_id_seq') PRIMARY KEY,
  customer_id INT NOT NULL,
  table_id INT NOT NULL,
  order_timestamp BIGINT NOT NULL,
  order_status VARCHAR(20) CHECK (order_status IN ('DRAFT', 'CONFIRMED', 'PREPARING', 'READY', 'SERVED', 'COMPLETED', 'CANCELLED'))
);

CREATE TABLE order_items (
  order_id INT,
  item_id INT,
  quantity INT CHECK (quantity > 0),
  PRIMARY KEY (order_id, item_id),
  FOREIGN KEY (order_id) REFERENCES orders(id),
  FOREIGN KEY (item_id) REFERENCES base_item(id)
);

-- Insert menu items
INSERT INTO base_item (name, description, price, image_url, calories, protein, carbs, fat, category) VALUES
('Tacos al Pastor', 'Three corn tortillas filled with marinated pork, pineapple, onions, and cilantro. Served with salsa.', 
12.99, 'https://placehold.co/300x300', 550, 35, 60, 20, 'MAIN'),

('Enchiladas Verdes', 'Three corn tortillas rolled with shredded chicken, covered in green tomatillo sauce, melted cheese, and sour cream. Served with rice and beans.',
14.99, 'https://placehold.co/300x300', 700, 40, 75, 30, 'MAIN'),

('Chilles Rellenos', 'Poblano peppers stuffed with cheese, battered, and fried. Served with tomato sauce, rice, and beans.',
15.99, 'https://placehold.co/300x300', 650, 25, 50, 35, 'MAIN'),

('Carne Asada', 'Grilled marinated steak, served with guacamole, rice, beans, and warm tortillas.',
18.99, 'https://placehold.co/300x300', 800, 50, 70, 40, 'MAIN'),

('Tamales', 'Two steamed corn masa tamales filled with chicken or pork, wrapped in corn husks. Served with salsa.',
10.99, 'https://placehold.co/300x300', 500, 20, 60, 15, 'MAIN'),

('Chips & Salsa', 'Crisp, golden tortilla chips served with a zesty, house-made tomato salsa.', 
5.99, 'https://placehold.co/300x300', 250, 4, 30, 12, 'STARTER'),

('Fresh Guacamole', 'Creamy mashed avocados blended with lime, cilantro, tomatoes, and red onions.',
7.99, 'https://placehold.co/300x300', 320, 4, 18, 28, 'STARTER'),

('Elote (Mexican Street Corn)', 'Grilled corn on the cob slathered in a creamy chili-lime sauce and sprinkled with cotija cheese.',
6.99, 'https://placehold.co/300x300', 350, 9, 45, 14, 'STARTER'),

('Vegetarian Burrito', 'A hearty mix of black beans, rice, grilled veggies, and spicy salsa wrapped in a soft flour tortilla.', 
9.99, 'https://placehold.co/300x300', 550, 18, 80, 15, 'MAIN'),

('Mexican Rice', 'Fluffy, tomato-infused rice seasoned with traditional spices and garnished with fresh cilantro.', 
3.99, 'https://placehold.co/300x300', 220, 4, 40, 5, 'SIDE'),

('Refried Beans', 'Creamy pinto beans slow-cooked with aromatic spices.', 
3.99, 'https://placehold.co/300x300', 210, 9, 30, 6, 'SIDE'),

('Street Corn Salad', 'A deconstructed take on elote with grilled corn, red bell peppers, onions, and a light lime dressing.', 
4.99, 'https://placehold.co/300x300', 250, 6, 35, 10, 'SIDE'),

('Churros', 'Crispy fried dough dusted with cinnamon sugar, served with a side of rich chocolate dipping sauce.', 
5.99, 'https://placehold.co/300x300', 400, 6, 60, 18, 'DESSERT'),

('Flan', 'A silky caramel custard topped with a luscious caramel sauce.', 
4.99, 'https://placehold.co/300x300', 350, 8, 40, 15, 'DESSERT'),

('Tres Leches Cake', 'Moist sponge cake soaked in three types of milk and topped with whipped cream.', 
6.99, 'https://placehold.co/300x300', 500, 10, 70, 20, 'DESSERT'),

('Sopapillas', 'Light and airy fried pastry drizzled with honey and a dusting of powdered sugar.', 
5.49, 'https://placehold.co/300x300', 420, 5, 50, 20, 'DESSERT');

-- Insert allergy relationships
INSERT INTO allergen (baseitem_id, allergy) VALUES
(1, 'SOYBEANS'),
(1, 'WHEAT'),
(2, 'MILK'),
(2, 'WHEAT'),
(3, 'MILK'),
(3, 'EGGS'),
(3, 'WHEAT'),
(4, 'SOYBEANS'),
(5, 'SOYBEANS'),
(8, 'MILK'),
(9, 'WHEAT'),
(13, 'WHEAT'),
(13, 'MILK'),
(14, 'MILK'),
(14, 'EGGS'),
(15, 'MILK'),
(15, 'EGGS'),
(15, 'WHEAT'),
(16, 'WHEAT');

-- Insert dietary relationships
INSERT INTO dietary (baseitem_id, dietary) VALUES
(3, 'VEGAN'),
(4, 'GLUTENFREE'),
(5, 'GLUTENFREE'),
(6, 'VEGAN'),
(6, 'VEGETARIAN'),
(6, 'HALAL'),
(6, 'GLUTENFREE'),
(7, 'VEGAN'),
(7, 'VEGETARIAN'),
(7, 'HALAL'),
(7, 'GLUTENFREE'),
(8, 'VEGETARIAN'),
(8, 'HALAL'),
(8, 'GLUTENFREE'),
(9, 'VEGETARIAN'),
(10, 'VEGAN'),
(10, 'VEGETARIAN'),
(10, 'HALAL'),
(10, 'GLUTENFREE'),
(11, 'VEGAN'),
(11, 'VEGETARIAN'),
(11, 'HALAL'),
(11, 'GLUTENFREE'),
(12, 'VEGETARIAN'),
(12, 'HALAL'),
(12, 'GLUTENFREE'),
(14, 'VEGETARIAN'),
(15, 'VEGETARIAN'),
(16, 'HALAL');