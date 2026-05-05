create database canteen_db;
use canteen_db;

CREATE TABLE `canteen` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `location` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
);

CREATE TABLE `menu` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `canteen_id` int(11) NOT NULL,
  `item_name` varchar(255) NOT NULL,
  `price` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id`),
  FOREIGN KEY (`canteen_id`) REFERENCES `canteen`(`id`) ON DELETE CASCADE
);

INSERT INTO `canteen` (`name`, `location`) VALUES
('Canteen A', 'Building 1'),
('Canteen B', 'Building 2'),
('Canteen C', 'Building 3');

INSERT INTO `menu` (`canteen_id`, `item_name`, `price`) VALUES
(1, 'Chicken Rice', 5.00),
(1, 'Beef Noodles', 6.50),
(2, 'Vegetable Stir Fry', 4.00),
(2, 'Fish Curry', 7.00),
(3, 'Pasta', 5.50),
(3, 'Salad', 4.50);

CREATE INDEX idx_canteen_name ON `canteen`(`name`);
CREATE INDEX idx_menu_item_name ON `menu`(`item_name`);

