SELECT
    d.department_id,
    d.department_name,
    e.employee_id,
    e.employee_name
FROM join_employees AS e
RIGHT JOIN join_departments AS d
    ON d.department_id = e.department_id
ORDER BY d.department_id, e.employee_id;
