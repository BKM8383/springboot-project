package com.employee.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.employee.dao.EmployeeDao;
import com.employee.dto.EmployeeRequest;
import com.employee.dto.EmployeeResponse;
import com.employee.exception.ResourceNotFoundException;
import com.employee.mapper.EmployeeMapper;
import com.employee.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao employeeDao;

    public EmployeeServiceImpl(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public EmployeeResponse getEmployeeById(int id) {
        Employee emp = employeeDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        return EmployeeMapper.toResponse(emp);
    }

    @Override
    public List<EmployeeResponse> getAllEmployeesByClient(int clientId, int page, int size) {
        return employeeDao.findByClientId(clientId, page, size)
                .stream().map(EmployeeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponse addOrUpdateEmployee(EmployeeRequest request) {
        Employee emp = employeeDao.save(EmployeeMapper.toEntity(request));
        return EmployeeMapper.toResponse(emp);
    }

    @Override
    public List<EmployeeResponse> getEmployeesByDesignation(String designation) {
        return employeeDao.findByDesignation(designation)
                .stream().map(EmployeeMapper::toResponse)
                .collect(Collectors.toList());
    }
}
