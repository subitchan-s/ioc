SELECT
    e.employee_id,
    e.employee_name,
    d.department_name
FROM join_employees AS e
INNER JOIN join_departments AS d
    ON d.department_id = e.department_id
ORDER BY e.employee_id;
