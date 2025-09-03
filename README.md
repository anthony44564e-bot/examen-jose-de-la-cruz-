# zxRentCar – Sistema de Alquiler de Vehículos

Aplicación de escritorio en JavaFX para registrar clientes de alquiler de vehículos.

## Funcionalidades
- Registro de clientes
- Validación de edad >= 18 años y tarjeta de crédito obligatoria
- Botón GUARDAR y LIMPIAR
- TableView con clientes registrados

## Base de datos MySQL
CREATE DATABASE zxRentCar;
CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    cedula VARCHAR(20) NOT NULL,
    tarjeta_credito VARCHAR(20) NOT NULL,
    vehiculo VARCHAR(50) NOT NULL,
    fecha_inicio DATE,
    fecha_fin DATE
);