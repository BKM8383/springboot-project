package com.employee.service;

import java.util.List;

import com.employee.dto.EmployeeRequest;
import com.employee.dto.EmployeeResponse;

public interface EmployeeService {
    EmployeeResponse getEmployeeById(int id);
    List<EmployeeResponse> getAllEmployeesByClient(int clientId, int page, int size);
    EmployeeResponse addOrUpdateEmployee(EmployeeRequest request);
    List<EmployeeResponse> getEmployeesByDesignation(String designation);
}
