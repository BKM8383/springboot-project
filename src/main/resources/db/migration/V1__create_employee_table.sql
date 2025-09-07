CREATE TABLE employee (
  id INT AUTO_INCREMENT PRIMARY KEY,
  client_id INT NOT NULL,
  name VARCHAR(255) NOT NULL,
  last_modified_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  designation VARCHAR(150),
  emp_id_code VARCHAR(100) NOT NULL,
  enabled TINYINT(1) NOT NULL DEFAULT 1,
  CONSTRAINT uq_client_empcode UNIQUE (client_id, emp_id_code)
);

CREATE INDEX idx_employee_client_designation ON employee (client_id, designation);