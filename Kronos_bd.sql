CREATE DATABASE IF NOT EXISTS kronos_manager;
USE kronos_manager;

CREATE TABLE User (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    telephone VARCHAR(20),
    address VARCHAR(255),
    type VARCHAR(50) NOT NULL,
    access_password VARCHAR(50),
    plan VARCHAR(50),
    health_observations TEXT,
    pay_status VARCHAR(50)
);

CREATE TABLE Access (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    date_time DATETIME NOT NULL,
    CONSTRAINT fk_access_user FOREIGN KEY (user_id) REFERENCES User(id) ON DELETE CASCADE
);

CREATE TABLE Payment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    `value` DECIMAL(10,2) NOT NULL,
    date_payment DATETIME NOT NULL,
    CONSTRAINT fk_payment_user FOREIGN KEY (user_id) REFERENCES User(id) ON DELETE CASCADE
);

-- test data
INSERT INTO User (name, telephone, address, type, access_password, plan, health_observations, pay_status) VALUES
('Naruto Uzumaki', '(11) 98765-1001', 'Av. Konoha, 100 - Bairro das Aldeias', 'Aluno', '1234', 'Anual', 'N/D', 'Em dia'),
('Mikasa Ackerman', '(11) 99881-2003', 'Muralha Rose', 'Aluno', '5678', 'Trimestral', 'N/D', 'Em dia');

INSERT INTO Access (user_id, date_time) VALUES
(1, NOW()),
(2, NOW());

INSERT INTO Payment (user_id, `value`, date_payment) VALUES
(1, 840.00, NOW()),
(2, 210.00, NOW());

SELECT * FROM User;
SELECT * FROM Access;
SELECT * FROM Payment;