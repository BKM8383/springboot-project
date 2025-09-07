package com.employee.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employee.dto.EmployeeRequest;
import com.employee.dto.EmployeeResponse;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/clients/{clientId}/employees")
@Validated
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> list(
            @PathVariable("clientId") Integer clientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        List<EmployeeResponse> list = service.getAllEmployeesByClient(clientId, page, size);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> get(
            @PathVariable("clientId") Integer clientId,
            @PathVariable("id") Integer id) {

        EmployeeResponse resp = service.getEmployeeById(id);
        return ResponseEntity.ok(resp);
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> createOrUpdate(
            @PathVariable("clientId") Integer clientId,
            @Valid @RequestBody EmployeeRequest req) {

        // enforce consistent clientId
        req.setClientId(clientId);
        EmployeeResponse resp = service.addOrUpdateEmployee(req);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/designation/{designation}")
    public ResponseEntity<List<EmployeeResponse>> byDesignation(
            @PathVariable("clientId") Integer clientId,
            @PathVariable("designation") String designation,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        List<EmployeeResponse> r = service.getEmployeesByDesignation( designation);
        return ResponseEntity.ok(r);
    }
}

