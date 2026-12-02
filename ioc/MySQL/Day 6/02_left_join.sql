SELECT
    d.department_id,
    d.department_name,
    e.employee_id,
    e.employee_name
FROM join_departments AS d
LEFT JOIN join_employees AS e
    ON e.department_id = d.department_id
ORDER BY d.department_id, e.employee_id;
