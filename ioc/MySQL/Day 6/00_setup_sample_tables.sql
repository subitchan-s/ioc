CREATE TABLE IF NOT EXISTS join_departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(80) NOT NULL
);

CREATE TABLE IF NOT EXISTS join_employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(80) NOT NULL,
    department_id INT NULL,
    manager_id INT NULL,
    CONSTRAINT fk_join_employees_department
        FOREIGN KEY (department_id) REFERENCES join_departments (department_id),
    CONSTRAINT fk_join_employees_manager
        FOREIGN KEY (manager_id) REFERENCES join_employees (employee_id)
);

INSERT INTO join_departments (department_id, department_name)
VALUES
    (10, 'Engineering'),
    (20, 'Marketing'),
    (30, 'Support'),
    (40, 'Research')
ON DUPLICATE KEY UPDATE
    department_name = VALUES(department_name);

INSERT INTO join_employees (employee_id, employee_name, department_id, manager_id)
VALUES
    (101, 'Avery', 10, NULL),
    (102, 'Blake', 20, NULL),
    (103, 'Casey', 10, 101),
    (104, 'Drew', 30, 102),
    (105, 'Emery', NULL, 101)
ON DUPLICATE KEY UPDATE
    employee_name = VALUES(employee_name),
    department_id = VALUES(department_id),
    manager_id = VALUES(manager_id);
