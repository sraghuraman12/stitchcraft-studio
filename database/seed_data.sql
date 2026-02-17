-- StitchCraft Studio Seed Data
-- Sample data for testing and demonstration

-- Fabrics
INSERT INTO fabrics (name, type, color, pattern, quantity_yards, cost_per_yard, purchase_date, vendor, location, notes) VALUES
('Red Fleece Premium', 'fleece', 'red', 'solid', 8.5, 12.99, '2024-01-15 00:00:00', 'Fabric Mart', 'Cabinet A - Shelf 1', 'Perfect for coozies and bowl holders'),
('Navy Cotton Canvas', 'cotton', 'navy', 'solid', 12.0, 9.99, '2024-01-20 00:00:00', 'Jo-Ann Fabrics', 'Cabinet A - Shelf 2', 'Great for linings'),
('White Vinyl', 'vinyl', 'white', 'solid', 5.5, 15.99, '2024-02-01 00:00:00', 'Fabric.com', 'Cabinet B - Shelf 1', 'Waterproof material'),
('Black Fleece', 'fleece', 'black', 'solid', 10.0, 12.99, '2024-02-05 00:00:00', 'Fabric Mart', 'Cabinet A - Shelf 1', 'Popular for team coozies'),
('Holiday Print Cotton', 'cotton', 'multi', 'snowflakes', 6.0, 11.99, '2023-11-15 00:00:00', 'Hobby Lobby', 'Cabinet C - Shelf 1', 'Seasonal designs'),
('Pink Fleece', 'fleece', 'pink', 'solid', 4.5, 12.99, '2024-01-25 00:00:00', 'Fabric Mart', 'Cabinet A - Shelf 1', 'Good for custom orders'),
('Green Cotton', 'cotton', 'green', 'solid', 7.5, 9.99, '2024-02-10 00:00:00', 'Jo-Ann Fabrics', 'Cabinet A - Shelf 2', 'Sports team color'),
('Purple Vinyl', 'vinyl', 'purple', 'solid', 3.0, 15.99, '2024-02-12 00:00:00', 'Fabric.com', 'Cabinet B - Shelf 1', 'Low stock - reorder soon');

-- Threads
INSERT INTO threads (brand, color_code, color_name, quantity_spools, spool_size, cost_per_spool, location, notes) VALUES
('Brother', '001', 'Black', 15, '1000m', 4.99, 'Thread Rack 1', 'Most used color'),
('Brother', '002', 'White', 12, '1000m', 4.99, 'Thread Rack 1', 'Second most used'),
('Brother', '015', 'Navy', 8, '1000m', 4.99, 'Thread Rack 1', 'Popular for team colors'),
('Brother', '020', 'Red', 10, '1000m', 4.99, 'Thread Rack 1', 'Team colors'),
('Gütermann', '100', 'Gold Metallic', 5, '500m', 7.99, 'Thread Rack 2', 'Special occasion designs'),
('Brother', '035', 'Pink', 6, '1000m', 4.99, 'Thread Rack 1', 'Custom orders'),
('Brother', '040', 'Green', 7, '1000m', 4.99, 'Thread Rack 1', 'Sports teams'),
('Brother', '045', 'Purple', 4, '1000m', 4.99, 'Thread Rack 1', 'Custom designs'),
('Gütermann', '200', 'Silver Metallic', 3, '500m', 7.99, 'Thread Rack 2', 'Premium designs'),
('Brother', '050', 'Orange', 5, '1000m', 4.99, 'Thread Rack 1', 'Fall/Halloween designs');

-- Supplies
INSERT INTO supplies (name, category, quantity, unit, cost_per_unit, location, notes) VALUES
('14 inch Zippers', 'zippers', 50, 'pieces', 1.25, 'Supply Drawer 1', 'Standard coozie size'),
('20 inch Zippers', 'zippers', 30, 'pieces', 1.50, 'Supply Drawer 1', 'Bowl holder size'),
('Cotton Batting', 'batting', 10, 'yards', 8.99, 'Cabinet C - Shelf 2', 'For insulation'),
('Tear-Away Stabilizer', 'stabilizer', 15, 'yards', 6.99, 'Cabinet C - Shelf 3', 'Embroidery backing'),
('Water Soluble Stabilizer', 'stabilizer', 8, 'yards', 9.99, 'Cabinet C - Shelf 3', 'Premium embroidery'),
('Velcro Strips', 'fasteners', 25, 'pieces', 0.75, 'Supply Drawer 2', 'Various projects'),
('Elastic Bands', 'fasteners', 40, 'yards', 1.99, 'Supply Drawer 2', 'Bowl holders'),
('Snaps', 'fasteners', 100, 'pieces', 0.25, 'Supply Drawer 3', 'Alternative closures');

-- Customers
INSERT INTO customers (name, email, phone, address, notes) VALUES
('Jefferson High School', 'athletics@jefferson-hs.edu', '555-0101', '123 School Rd, Springfield', 'Regular customer - team orders'),
('Sarah Johnson', 'sarah.j@email.com', '555-0102', '456 Oak St, Springfield', 'Custom coozie designs'),
('Springfield Dance Academy', 'info@sda-dance.com', '555-0103', '789 Dance Blvd, Springfield', 'Costume repairs'),
('Mike Williams', 'mike.w@email.com', '555-0104', '321 Elm St, Springfield', 'Bowl holders for gift shop'),
('Emma Davis', 'emma.d@email.com', '555-0105', '654 Pine St, Springfield', 'Holiday themed items'),
('River Valley Church', 'events@rivervalley.org', '555-0106', '987 Church Ln, Springfield', 'Bulk orders for events');

-- Designs
INSERT INTO designs (name, category, file_path, complexity, estimated_time_minutes, tags, notes) VALUES
('Eagle Mascot', 'sports', '/designs/eagle-mascot.dst', 'medium', 30, '["sports","school","mascot"]', 'Popular with Jefferson HS'),
('Snowflake Pattern', 'holiday', '/designs/snowflake.dst', 'simple', 15, '["holiday","winter","christmas"]', 'Holiday season special'),
('Team Logo Template', 'sports', '/designs/team-logo.dst', 'complex', 45, '["sports","custom","team"]', 'Customizable for team names'),
('Monogram Circle', 'custom', '/designs/monogram-circle.dst', 'simple', 20, '["monogram","custom","personalized"]', 'Single letter designs'),
('Dance Shoes', 'dance', '/designs/dance-shoes.dst', 'medium', 25, '["dance","ballet","performance"]', 'Popular with dance academy'),
('Football Helmet', 'sports', '/designs/football-helmet.dst', 'medium', 35, '["sports","football","team"]', 'Fall season popular'),
('Basketball', 'sports', '/designs/basketball.dst', 'simple', 20, '["sports","basketball","team"]', 'Quick design'),
('Heart Pattern', 'custom', '/designs/heart.dst', 'simple', 15, '["valentine","heart","love"]', 'Valentine''s Day special');

-- Orders
INSERT INTO orders (customer_id, order_date, due_date, status, product_type, quantity, customization, price, cost, profit, notes) VALUES
(1, '2024-02-01 00:00:00', '2024-02-15 00:00:00', 'completed', 'coozie', 24, 'Team name: Eagles, Color: Navy/Gold', 288.00, 192.00, 96.00, 'Team order - delivered on time'),
(2, '2024-02-05 00:00:00', '2024-02-20 00:00:00', 'in_progress', 'coozie', 6, 'Custom monogram: SJ', 72.00, 42.00, 30.00, 'Rush order requested'),
(3, '2024-02-08 00:00:00', '2024-02-22 00:00:00', 'in_progress', 'costume_repair', 1, 'Replace zipper on dance costume', 45.00, 15.00, 30.00, 'Delicate fabric'),
(4, '2024-02-10 00:00:00', '2024-03-01 00:00:00', 'pending', 'bowl_holder', 12, 'Gift shop - assorted colors', 180.00, 108.00, 72.00, 'Monthly standing order'),
(5, '2024-02-12 00:00:00', '2024-02-28 00:00:00', 'pending', 'coozie', 8, 'Snowflake design - holiday theme', 96.00, 56.00, 40.00, 'End of season clearance'),
(6, '2024-02-14 00:00:00', '2024-03-15 00:00:00', 'pending', 'coozie', 50, 'Church event - custom logo', 600.00, 375.00, 225.00, 'Large bulk order');

-- Projects (linked to orders)
INSERT INTO projects (order_id, design_id, status, time_spent_minutes, start_date, completion_date, notes) VALUES
(1, 1, 'completed', 180, '2024-02-02 00:00:00', '2024-02-14 00:00:00', 'Smooth production run'),
(2, 4, 'in_progress', 45, '2024-02-06 00:00:00', NULL, 'Working on prototypes'),
(3, 5, 'in_progress', 30, '2024-02-09 00:00:00', NULL, 'Careful with sequins');

-- Project Materials (what was used in completed projects)
INSERT INTO project_materials (project_id, material_type, material_id, quantity_used, unit) VALUES
(1, 'fabric', 2, 3.5, 'yards'),
(1, 'thread', 3, 1, 'spool'),
(1, 'supply', 1, 24, 'pieces'),
(2, 'fabric', 1, 0.75, 'yards'),
(2, 'thread', 1, 0.2, 'spool');

-- Inventory Transactions (track usage and purchases)
INSERT INTO inventory_transactions (transaction_type, item_type, item_id, quantity, unit, cost, reference_type, reference_id, notes) VALUES
('usage', 'fabric', 2, 3.5, 'yards', 34.97, 'project', 1, 'Used for Jefferson HS order'),
('usage', 'thread', 3, 1.0, 'spools', 4.99, 'project', 1, 'Navy thread for Eagles'),
('purchase', 'fabric', 8, 3.0, 'yards', 47.97, 'purchase', NULL, 'New inventory'),
('usage', 'fabric', 1, 0.75, 'yards', 9.74, 'project', 2, 'Red fleece for custom coozie');

-- Agent Logs (sample agent execution history)
INSERT INTO agent_logs (agent_type, operation, input_params, output_result, status, execution_time_ms, created_at, completed_at) VALUES
('inventory', 'check_stock', '{}', '{"lowStockItems": 2, "recommendations": "Reorder purple vinyl and silver thread"}', 'completed', 1250, '2024-02-10 09:00:00', '2024-02-10 09:00:01'),
('order', 'calculate_price', '{"productType": "coozie", "quantity": 24}', '{"materialCost": 192.00, "recommendedPrice": 288.00}', 'completed', 850, '2024-02-01 10:30:00', '2024-02-01 10:30:01'),
('design', 'suggest_fabrics', '{"designId": 1}', '{"recommendations": "Navy cotton or black fleece work well"}', 'completed', 950, '2024-02-01 11:00:00', '2024-02-01 11:00:01');
