SELECT
    SUM(quantity * unit_price) AS total_revenue
FROM order_items;




SELECT
    order_id,
    SUM(quantity * unit_price) AS order_total
FROM order_items
GROUP BY order_id;


SELECT
    order_id
FROM order_items
GROUP BY order_id
HAVING SUM(quantity * unit_price) > 1000;


SELECT
    customer_id,
    COUNT(*) AS total_orders
FROM orders
GROUP BY customer_id
HAVING COUNT(*) > 1;


WITH ranks AS (
    SELECT
        salary,
        DENSE_RANK() OVER (
            ORDER BY salary DESC
        ) AS rnk
    FROM employees
)
SELECT DISTINCT salary
FROM ranks
WHERE rnk = 3;


SELECT* from employees;



WITH dept_avg AS (
    SELECT
        department_id,
        AVG(salary) AS avg_salary
    FROM employees
    GROUP BY department_id
)
SELECT
    e.employee_name,
    e.department_id,
    e.salary,
    d.avg_salary
FROM employees e
JOIN dept_avg d
    ON e.department_id = d.department_id
WHERE e.salary > d.avg_salary;

