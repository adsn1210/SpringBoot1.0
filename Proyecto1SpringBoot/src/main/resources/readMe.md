# DATABASE SCRIPT

CREATE DATABASE gestion_clientes;
use gestion_clientes;

CREATE TABLE cliente(
id INT PRIMARY KEY AUTO_INCREMENT,
nombre VARCHAR(250),
apellido VARCHAR(250),
numeroTelefono VARCHAR(20)
);

CREATE USER 'usuario_app'@'localhost' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON gestion_clientes.* TO 'usuario_app'@'localhost';
FLUSH PRIVILEGES;