INSERT INTO public.product_entity (name, qty)
VALUES
('Rice (Basmati)', 100),
('Wheat Flour (Atta)', 80),
('Sugar', 50),
('Salt', 30),
('Cooking Oil', 60),
('Milk', 40),
('Eggs', 200),
('Bread', 25),
('Butter', 15),
('Cheese', 20),
('Onions', 70),
('Potatoes', 90),
('Tomatoes', 65),
('Apples', 45),
('Bananas', 60),
('Oranges', 40),
('Chicken', 35),
('Paneer', 25),
('Lentils (Dal)', 55),
('Tea Powder', 20)
ON CONFLICT (name) DO NOTHING;
