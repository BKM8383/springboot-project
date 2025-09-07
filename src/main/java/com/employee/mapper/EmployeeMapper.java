package com.employee.mapper;

import com.employee.model.Employee;
import com.employee.dto.EmployeeResponse;
import com.employee.dto.EmployeeRequest;

public class EmployeeMapper {
    public static EmployeeResponse toResponse(Employee e) {
        if (e == null) return null;
        EmployeeResponse r = new EmployeeResponse();
        r.setId(e.getId());
        r.setClientId(e.getClientId());
        r.setName(e.getName());
        r.setDesignation(e.getDesignation());
        r.setEmpIdCode(e.getEmpIdCode());
        r.setEnabled(e.getEnabled());
        r.setLastModifiedDate(e.getLastModifiedDate());
        return r;
    }

    public static Employee toEntity(EmployeeRequest req) {
        Employee e = new Employee();
        e.setId(req.getId());
        e.setClientId(req.getClientId());
        e.setName(req.getName());
        e.setDesignation(req.getDesignation());
        e.setEmpIdCode(req.getEmpIdCode());
        e.setEnabled(req.getEnabled());
        return e;
    }

    public static void updateEntityFromRequest(Employee e, EmployeeRequest req) {
        if (req.getName() != null) e.setName(req.getName());
        e.setDesignation(req.getDesignation());
        e.setEmpIdCode(req.getEmpIdCode());
        if (req.getEnabled() != null) e.setEnabled(req.getEnabled());
    }
}
