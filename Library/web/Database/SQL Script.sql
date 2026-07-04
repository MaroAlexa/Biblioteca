CREATE DATABASE Library;

USE Library;

CREATE TABLE user (
    userId INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    pwd VARCHAR(50) NOT NULL
);

INSERT INTO user (name, email, pwd)
VALUES
('Alexa Madrigal', 'alexa@gmail.com', 'Admin123'),
('Juan Perez', 'juan@gmail.com', 'Admin123');


CREATE TABLE books (
    bookId INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    description VARCHAR(500) NOT NULL,
    category VARCHAR(50) NOT NULL,
    photo VARCHAR(500) NOT NULL
);

INSERT INTO books (title, author, description, category, photo)
VALUES
('Cien Años de Soledad', 'Gabriel García Márquez', 'Una novela clásica del realismo mágico que narra la historia de la familia Buendía.', 'Novela', 'https://walmartcr.vtexassets.com/arquivos/ids/962106/75976_01.jpg?v=638877677919930000'),

('El Principito', 'Antoine de Saint-Exupéry', 'Una historia sobre la amistad, el amor y la imaginación.', 'Infantil', 'https://cdn.shopify.com/s/files/1/1161/3498/files/9781937482978.jpg?v=1699120804'),

('Hábitos Atómicos', 'James Clear', 'Libro que enseña cómo desarrollar buenos hábitos y eliminar los malos.', 'Desarrollo Personal', 'https://www.libroclub.com/wp-content/uploads/2024/05/Libro-habitos-Atomicos.jpg'),

('Don Quijote de la Mancha', 'Miguel de Cervantes', 'Una de las obras más importantes de la literatura universal.', 'Clásico', 'https://m.media-amazon.com/images/I/81RJw4caAoL._AC_UF1000,1000_QL80_.jpg'),

('Cocorí', 'Joaquín Gutiérrez', 'Novela costarricense que narra las aventuras de un niño afrocaribeño y su amistad con una niña extranjera. Es una de las obras más conocidas de la literatura de Costa Rica.', 'Literatura Costarricense', 'https://m.media-amazon.com/images/I/81uToW-DwFL._SY500_.jpg'),

('Harry Potter y la Piedra Filosofal', 'J. K. Rowling', 'Primera novela de la famosa saga de Harry Potter.', 'Fantasía', 'https://production-tailoy-repo-magento-statics.s3.amazonaws.com/imagenes/872x872/productos/i/h/a/harry-potter-y-la-piedra-filosofal-47543-default-1.jpg');


CREATE TABLE enrollment (
    enrollmentId INT AUTO_INCREMENT PRIMARY KEY,
    userId INT NOT NULL,
    bookId INT NOT NULL,

    FOREIGN KEY (userId) REFERENCES user(userId),
    FOREIGN KEY (bookId) REFERENCES books(bookId)
);

INSERT INTO enrollment (userId, bookId)
VALUES
(1,1),
(1,3),
(1,5),
(2,2),
(2,4),
(2,6);