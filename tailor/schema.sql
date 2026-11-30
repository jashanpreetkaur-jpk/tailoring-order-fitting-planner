DROP DATABASE IF EXISTS TailoringPlanner;
CREATE DATABASE TailoringPlanner;
USE TailoringPlanner;

CREATE TABLE Customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    phone       VARCHAR(20),
    address     VARCHAR(200)
);

CREATE TABLE Measurement (
    measurement_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id    INT NOT NULL UNIQUE,
    chest          DOUBLE, waist DOUBLE, hip DOUBLE,
    shoulder       DOUBLE, sleeve DOUBLE, length DOUBLE,
    notes          VARCHAR(200),
    FOREIGN KEY (customer_id) REFERENCES Customer(customer_id)
);

CREATE TABLE Tailor (
    tailor_id INT AUTO_INCREMENT PRIMARY KEY,
    name      VARCHAR(100) NOT NULL
);

CREATE TABLE TailoringOrder (
    order_id         INT AUTO_INCREMENT PRIMARY KEY,
    customer_id      INT NOT NULL,
    garment          VARCHAR(50) NOT NULL,
    quantity         INT NOT NULL,
    alterations      VARCHAR(200),
    order_date       DATE NOT NULL,
    due_date         DATE NOT NULL,
    total_amount     DOUBLE NOT NULL,
    status           VARCHAR(30) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES Customer(customer_id)
);

CREATE TABLE Appointment (
    appointment_id   INT AUTO_INCREMENT PRIMARY KEY,
    order_id         INT NOT NULL,
    tailor_id        INT NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    notes            VARCHAR(200),
    FOREIGN KEY (order_id)  REFERENCES TailoringOrder(order_id),
    FOREIGN KEY (tailor_id) REFERENCES Tailor(tailor_id)
);

CREATE TABLE Payment (
    payment_id     INT AUTO_INCREMENT PRIMARY KEY,
    order_id       INT NOT NULL,
    amount         DOUBLE NOT NULL,
    payment_date   DATE NOT NULL,
    payment_method VARCHAR(20),
    FOREIGN KEY (order_id) REFERENCES TailoringOrder(order_id)
);

CREATE TABLE OrderStatusHistory (
    history_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id   INT NOT NULL,
    status     VARCHAR(30) NOT NULL,
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES TailoringOrder(order_id)
);

INSERT INTO Tailor(name) VALUES ('Aman'), ('Ravi'), ('Simran');




USE TailoringPlanner;
DESCRIBE TailoringOrder;


USE TailoringPlanner;
SHOW TABLES;