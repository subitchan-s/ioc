SELECT
    employee.employee_name AS employee_name,
    manager.employee_name AS manager_name
FROM join_employees AS employee
LEFT JOIN join_employees AS manager
    ON manager.employee_id = employee.manager_id
ORDER BY employee.employee_id;
