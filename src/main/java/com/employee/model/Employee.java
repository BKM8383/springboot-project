package com.employee.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity; // Using jakarta.persistence just for annotations, but not using Spring Data
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "employee", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"client_id", "emp_id_code"}, name = "uq_client_empcode")
})
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "client_id", nullable = false)
    private Integer clientId;

    @Column(nullable = false)
    private String name;

    @Column(name = "last_modified_date", nullable = false)
    @UpdateTimestamp
    private LocalDateTime lastModifiedDate;

    @Column(length = 150)
    private String designation;

    @Column(name = "emp_id_code", nullable = false)
    private String empIdCode;

    @Column(name = "enabled", nullable = false)
    @ColumnDefault("1")
    private Boolean enabled = Boolean.TRUE;

    // getters & setters (or Lombok @Getter/@Setter)
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getClientId() { return clientId; }
    public void setClientId(Integer clientId) { this.clientId = clientId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDateTime getLastModifiedDate() { return lastModifiedDate; }
    public void setLastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public String getEmpIdCode() { return empIdCode; }
    public void setEmpIdCode(String empIdCode) { this.empIdCode = empIdCode; }
    public Boolean getEnabled() { return enabled; }
    public void setEnabled(Boolean enabled) { this.enabled = enabled; }
}
