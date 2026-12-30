SELECT e.employee_id FROM Employees e
LEFT JOIN Salaries s ON s.employee_id=e.employee_id
WHERE s.salary is NULL
UNION 
SELECT s.employee_id FROM Employees e
RIGHT JOIN Salaries s ON s.employee_id=e.employee_id
WHERE e.name is NULL 
ORDER BY employee_id 
