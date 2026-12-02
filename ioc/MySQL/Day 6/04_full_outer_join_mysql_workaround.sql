SELECT
    d.department_id,
    d.department_name,
    e.employee_id,
    e.employee_name
FROM join_departments AS d
LEFT JOIN join_employees AS e
    ON e.department_id = d.department_id

UNION ALL

SELECT
    d.department_id,
    d.department_name,
    e.employee_id,
    e.employee_name
FROM join_employees AS e
LEFT JOIN join_departments AS d
    ON d.department_id = e.department_id
WHERE d.department_id IS NULL
ORDER BY department_id, employee_id;
