package com.esocial.esocialsystems.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "monthly_salary", nullable = false)
    private BigDecimal monthlySalary;

    @ManyToOne
    @JoinColumn(name = "employer_id", nullable = false)
    private Employer employer;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
    private List<SalaryDetail> salaryDetails;


    public Employee() {}

    public Employee(String fullName, BigDecimal monthlySalary, Employer employer) {
        this.fullName = fullName;
        this.monthlySalary = monthlySalary;
        this.employer = employer;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public BigDecimal getMonthlySalary() { return monthlySalary; }
    public void setMonthlySalary(BigDecimal monthlySalary) { this.monthlySalary = monthlySalary; }

    public Employer getEmployer() { return employer; }
    public void setEmployer(Employer employer) { this.employer = employer; }

    public List<SalaryDetail> getSalaryDetails() { return salaryDetails; }
    public void setSalaryDetails(List<SalaryDetail> salaryDetails) { this.salaryDetails = salaryDetails; }
}