CREATE DATABASE IF NOT EXISTS Personajes
 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE Personajes;

-- Solo estructura. Los datos (usuarios, categorías y personajes de ejemplo)
-- los inserta automáticamente DataSeeder.java la primera vez que arranca la app.
-- (Las contraseñas se guardan con BCrypt, por eso no se insertan desde SQL.)

DROP TABLE IF EXISTS `Character`;
DROP TABLE IF EXISTS Category;
DROP TABLE IF EXISTS Users;

CREATE TABLE Users (
 id INT NOT NULL AUTO_INCREMENT,
 username VARCHAR(50) NOT NULL,
 email VARCHAR(120) NOT NULL,
 password VARCHAR(255) NOT NULL,
 country VARCHAR(60),
 role VARCHAR(20) NOT NULL,          -- BASIC | MEDIUM | ADMIN
 PRIMARY KEY (id),
 UNIQUE KEY uk_users_username (username),
 UNIQUE KEY uk_users_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE Category (
 id INT NOT NULL AUTO_INCREMENT,
 name VARCHAR(100) NOT NULL,
 description TEXT,
 PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `Character` (
 id INT NOT NULL AUTO_INCREMENT,
 name VARCHAR(150) NOT NULL,
 alias VARCHAR(150),
 universe VARCHAR(100),
 description TEXT,
 power VARCHAR(255),
 category_id INT,
 owner_id INT,                       -- usuario que creó el personaje
 PRIMARY KEY (id),
 CONSTRAINT fk_character_category FOREIGN KEY (category_id)
  REFERENCES Category(id) ON UPDATE RESTRICT ON DELETE RESTRICT,
 CONSTRAINT fk_character_owner FOREIGN KEY (owner_id)
  REFERENCES Users(id) ON UPDATE RESTRICT ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
