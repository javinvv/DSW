-- =========================================================
-- MovieStore (MySQL 8+)
-- Tablas: Category (1) ---- (N) Movie
-- Datos de ejemplo en castellano
-- =========================================================

CREATE DATABASE IF NOT EXISTS MovieStore
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE MovieStore;

-- Para poder re-ejecutar el script sin errores
DROP TABLE IF EXISTS Movie;
DROP TABLE IF EXISTS Category;

-- -------------------------
-- Tabla Category
-- -------------------------
CREATE TABLE Category (
  id INT NOT NULL AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  description LONGTEXT,
  PRIMARY KEY (id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

-- -------------------------
-- Tabla Movie
-- -------------------------
CREATE TABLE Movie (
  id INT NOT NULL AUTO_INCREMENT,
  title VARCHAR(150) NOT NULL,
  synopsis LONGTEXT,
  stock INT NULL,
  price DECIMAL(10,2) NULL,
  category_id INT NULL,
  PRIMARY KEY (id),
  CONSTRAINT chk_movie_stock_nonneg CHECK (stock IS NULL OR stock >= 0),
  CONSTRAINT chk_movie_price_nonneg CHECK (price IS NULL OR price >= 0),
  CONSTRAINT fk_movie_category
    FOREIGN KEY (category_id) REFERENCES Category(id)
    ON UPDATE RESTRICT
    ON DELETE RESTRICT
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

-- -------------------------
-- Datos de ejemplo: Category
-- -------------------------
INSERT INTO Category (name, description) VALUES
('Acción', 'Películas centradas en combates, persecuciones, desafíos físicos y ritmo intenso.'),
('Aventura', 'Películas con énfasis en la exploración, viajes y descubrimientos.'),
('Drama', 'Películas que se centran en historias emocionales y desarrollo de personajes.'),
('Comedia', 'Películas diseñadas para entretener y hacer reír.'),
('Ciencia ficción', 'Películas basadas en conceptos futuristas, ciencia, tecnología o mundos alternativos.');

-- -------------------------
-- Datos de ejemplo: Movie
-- category_id: 1=Acción, 2=Aventura, 3=Drama, 4=Comedia, 5=Ciencia ficción
-- -------------------------
INSERT INTO Movie (title, synopsis, stock, price, category_id) VALUES
('Borde de batalla', 'Un soldado de élite lucha contra probabilidades imposibles en un conflicto global.', 10, 14.99, 1),
('Golpe final', 'Un agente retirado se ve obligado a volver a la acción para una última misión.', 0, 12.99, 1),
('Justicia urbana', 'Un grupo de vigilantes intenta frenar el crimen en una ciudad fuera de control.', 8, 11.99, 1),

('Horizontes perdidos', 'Un equipo de exploradores se adentra en territorios inexplorados.', 6, 13.99, 2),
('El templo oculto', 'Una arqueóloga descubre secretos enterrados durante siglos.', 0, 15.99, 2),
('Más allá del camino', 'Una aventura épica que lleva a sus protagonistas a lugares desconocidos.', 7, 14.49, 2),

('Silencio roto', 'Una historia sobre la pérdida, la redención y la esperanza.', 9, 10.99, 3),
('La última carta', 'Un drama emotivo que recorre décadas de historia familiar.', 3, 12.49, 3),
('Caminos cruzados', 'Dos vidas se entrelazan tras un suceso que lo cambia todo.', 0, 11.49, 3),

('A carcajadas', 'Una cadena de imprevistos desemboca en situaciones disparatadas.', 12, 9.99, 4),
('Caos en la oficina', 'Una comedia laboral llena de personajes absurdos y momentos surrealistas.', 10, 8.99, 4),
('Reunión familiar', 'Una quedada aparentemente normal se convierte en un desastre cómico.', 6, 9.49, 4),

('Amanecer futuro', 'La humanidad se enfrenta a su destino en una era tecnológica avanzada.', 4, 16.99, 5),
('Cielos de neón', 'Una ciudad ciberpunk oculta secretos peligrosos bajo sus luces.', 2, 17.99, 5),
('Grieta temporal', 'Una científica fractura la línea del tiempo y desata consecuencias inesperadas.', 5, 15.49, 5);
