SELECT
    d.department_name,
    e.employee_name
FROM join_departments AS d
CROSS JOIN join_employees AS e
ORDER BY d.department_id, e.employee_id;
