CREATE DATABASE booking_rd;
USE booking_rd;

CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    correo VARCHAR(80) NOT NULL UNIQUE,
    clave VARCHAR(40) NOT NULL,
    telefono VARCHAR(20),
    tipo VARCHAR(10) NOT NULL          
);

CREATE TABLE artista (
    id_usuario INT PRIMARY KEY,
    nombre_artistico VARCHAR(60) NOT NULL,
    tipo_artista VARCHAR(30) NOT NULL,  
    genero VARCHAR(30) NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE cliente (
    id_usuario INT PRIMARY KEY,
    tipo_cliente VARCHAR(30) NOT NULL,  
    FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE precio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_artista INT NOT NULL,
    tipo_evento VARCHAR(30) NOT NULL,
    monto_dop DOUBLE NOT NULL,
    FOREIGN KEY (id_artista) REFERENCES usuario(id)
);

CREATE TABLE fecha_artista (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_artista INT NOT NULL,
    fecha DATE NOT NULL,
    estado VARCHAR(12) NOT NULL,        
    FOREIGN KEY (id_artista) REFERENCES usuario(id)
);

CREATE TABLE evento (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_artista INT NOT NULL,
    tipo_evento VARCHAR(30) NOT NULL,
    fecha DATE NOT NULL,
    moneda VARCHAR(3) NOT NULL,        
    total DOUBLE NOT NULL,              
    forma_pago VARCHAR(10) NOT NULL,    
    estado VARCHAR(12) NOT NULL,       
    FOREIGN KEY (id_cliente) REFERENCES usuario(id),
    FOREIGN KEY (id_artista) REFERENCES usuario(id)
);

CREATE TABLE pago (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_evento INT NOT NULL,
    numero_cuota INT NOT NULL,         
    monto DOUBLE NOT NULL,
    pagado BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (id_evento) REFERENCES evento(id)
);