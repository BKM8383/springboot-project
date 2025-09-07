package com.employee.dto;

import java.time.LocalDateTime;

public class EmployeeResponse {
    private Integer id;
    private Integer clientId;
    private String name;
    private String designation;
    private String empIdCode;
    private Boolean enabled;
    private LocalDateTime lastModifiedDate;

    public EmployeeResponse() {
    }

    public EmployeeResponse(Integer id, Integer clientId, String name, String designation, String empIdCode, Boolean enabled, LocalDateTime lastModifiedDate) {
        this.id = id;
        this.clientId = clientId;
        this.name = name;
        this.designation = designation;
        this.empIdCode = empIdCode;
        this.enabled = enabled;
        this.lastModifiedDate = lastModifiedDate;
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

    public LocalDateTime getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(LocalDateTime lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }
}
