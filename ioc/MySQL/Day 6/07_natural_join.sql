SELECT
    employee_id,
    employee_name,
    department_id,
    department_name
FROM join_employees
NATURAL JOIN join_departments
ORDER BY employee_id;
