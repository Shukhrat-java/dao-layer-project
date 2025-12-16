-- Запрос для поиска продуктов по имени клиента
-- Именованный параметр :name
SELECT DISTINCT o.product_name
FROM ORDERS o
INNER JOIN CUSTOMERS c ON o.customer_id = c.id
WHERE LOWER(c.name) = LOWER(:name)
ORDER BY o.product_name;