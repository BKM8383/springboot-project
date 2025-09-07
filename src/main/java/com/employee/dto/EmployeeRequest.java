package com.employee.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EmployeeRequest {

    private Integer id; // optional for update

    @NotNull
    private Integer clientId;

    @NotBlank
    @Size(max = 255)
    private String name;

    @Size(max = 150)
    private String designation;

    @NotBlank
    @Size(max = 100)
    private String empIdCode;

    private Boolean enabled = true;

    // No-args constructor
    public EmployeeRequest() {
    }

    // All-args constructor
    public EmployeeRequest(Integer id, Integer clientId, String name, String designation, String empIdCode, Boolean enabled) {
        this.id = id;
        this.clientId = clientId;
        this.name = name;
        this.designation = designation;
        this.empIdCode = empIdCode;
        this.enabled = enabled;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmpIdCode() {
        return empIdCode;
    }

    public void setEmpIdCode(String empIdCode) {
        this.empIdCode = empIdCode;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
}
