-- Создание таблицы CUSTOMERS (из предыдущего задания)
CREATE TABLE IF NOT EXISTS CUSTOMERS (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    age INT CHECK (age >= 0 AND age <= 150),
    phone_number VARCHAR(20)
);

-- Создание таблицы ORDERS
CREATE TABLE IF NOT EXISTS ORDERS (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date DATE DEFAULT CURRENT_DATE,
    customer_id INT NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2),
    FOREIGN KEY (customer_id) REFERENCES CUSTOMERS(id)
);

-- тестовые данные
INSERT INTO CUSTOMERS (name, surname, age, phone_number) VALUES
('Alexey', 'Ivanov', 28, '+79161234567'),
('ALEXEY', 'Petrov', 35, '+79169876543'),
('alexey', 'Sidorov', 42, '+79165544332'),
('Maria', 'Kuznetsova', 25, '+79167778899'),
('Dmitry', 'Smirnov', 30, '+79163332211'),
('Anna', 'Popova', 29, '+79164445566'),
('Ivan', 'Fedorov', 31, '+79161112233'),
('ivan', 'Sokolov', 27, '+79162223344');

INSERT INTO ORDERS (date, customer_id, product_name, amount) VALUES
('2024-01-15', 1, 'Laptop', 85000.00),
('2024-01-16', 2, 'Smartphone', 45000.00),
('2024-01-17', 3, 'Tablet', 32000.00),
('2024-01-18', 1, 'Headphones', 12000.00),
('2024-01-19', 4, 'Monitor', 28000.00),
('2024-01-20', 2, 'Keyboard', 5000.00),
('2024-01-21', 3, 'Mouse', 2500.00),
('2024-01-22', 5, 'Printer', 15000.00),
('2024-01-23', 6, 'Scanner', 18000.00),
('2024-01-24', 1, 'Webcam', 8000.00),
('2024-01-25', 7, 'Router', 6000.00),
('2024-01-26', 8, 'Flash drive', 3000.00),
('2024-01-27', 7, 'External hard drive', 12000.00);