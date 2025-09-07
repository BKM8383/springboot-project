package com.employee.dao;

import java.util.List;
import java.util.Optional;

import com.employee.model.Employee;

public interface EmployeeDao {
    Employee save(Employee employee);
    Optional<Employee> findById(Integer id);
    Optional<Employee> findByClientIdAndEmpCode(Integer clientId, String empCode);
    List<Employee> findByClientId(Integer clientId, int page, int size);
    List<Employee> findByClientIdAndDesignation(Integer clientId, String designation, int page, int size);
    long countByClientId(Integer clientId);
    Optional<Employee> findByDesignation(String designation);
}
