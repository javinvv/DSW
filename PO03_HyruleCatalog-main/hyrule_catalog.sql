-- Hyrule Catalog | DSW UT03 | MySQL 8.0.16+
-- Importación inicial en una base nueva: hyrule_catalog.
-- Las categorías son editoriales y las puntuaciones de popularidad son ficticias.

CREATE DATABASE hyrule_catalog CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hyrule_catalog;

CREATE TABLE game_categories (
  id INT NOT NULL AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_game_categories_name (name)
) ENGINE=InnoDB;

CREATE TABLE game (
  id INT NOT NULL AUTO_INCREMENT,
  name VARCHAR(150) NOT NULL,
  popularity SMALLINT NOT NULL,
  image_name VARCHAR(120) NOT NULL,
  category_id INT NOT NULL,
  CONSTRAINT chk_games_popularity CHECK (popularity BETWEEN 0 AND 100),
  CONSTRAINT fk_games_category FOREIGN KEY (category_id) REFERENCES game_categories(id),
  PRIMARY KEY (id)
) ENGINE=InnoDB;

INSERT INTO game_categories (id, name) VALUES
(1, 'Aventura clásica'),
(2, 'Aventura 3D'),
(3, 'Mundo abierto'),
(4, 'Aventura cooperativa'),
(5, 'Derivados de la saga'),
(6, 'Sin clasificar');

INSERT INTO game (id, name, popularity, image_name, category_id) VALUES
(1, 'The Legend of Zelda', 58, 'game-01.jpg', 1),
(2, 'A Link to the Past', 71, 'game-02.jpg', 1),
(3, 'Oracle of Ages', 84, 'game-03.jpg', 1),
(4, 'Ocarina of Time', 97, 'game-04.jpg', 2),
(5, 'Link''s Awakening DX', 54, 'game-05.jpg', 1),
(6, 'Majora''s Mask', 67, 'game-06.jpg', 2),
(7, 'The Adventure of Link', 80, 'game-07.jpg', 1),
(8, 'Twilight Princess', 93, 'game-08.jpg', 2),
(9, 'The Wind Waker', 50, 'game-09.jpg', 2),
(10, 'Oracle of Seasons', 63, 'game-10.jpg', 1),
(11, 'Four Swords Adventures', 76, 'game-11.jpg', 4),
(12, 'Phantom Hourglass', 89, 'game-12.jpg', 1),
(13, 'Link''s Awakening', 46, 'game-13.jpg', 1),
(14, 'Four Swords', 59, 'game-14.jpg', 4),
(15, 'Spirit Tracks', 72, 'game-15.jpg', 1),
(16, 'The Minish Cap', 85, 'game-16.jpg', 1),
(17, 'A Link Between Worlds', 98, 'game-17.jpg', 1),
(18, 'Skyward Sword', 55, 'game-18.jpg', 2),
(19, 'Breath of the Wild', 68, 'game-19.jpg', 3),
(20, 'Juego de la API (2ca)', 81, 'game-20.jpg', 6),
(21, 'Juego de la API (2cc)', 94, 'game-21.jpg', 6),
(22, 'Freshly-Picked Tingle''s Rosy Rupeeland', 51, 'game-22.jpg', 5),
(23, 'Tri Force Heroes', 64, 'game-23.jpg', 4),
(24, 'Hyrule Warriors', 77, 'game-24.jpg', 5),
(25, 'Hyrule Warriors Legends', 90, 'game-25.jpg', 5),
(26, 'Zelda''s Adventure', 47, 'game-26.jpg', 5),
(27, 'The Wand of Gamelon', 60, 'game-27.jpg', 5),
(28, 'The Faces of Evil', 73, 'game-28.jpg', 5);
