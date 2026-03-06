package com.esocial.esocialsystems.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "contributions")
public class Contribution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "salary_detail_id", nullable = false)
    private SalaryDetail salaryDetail;

    @Column(name = "employee_contribution", nullable = false)
    private BigDecimal employeeContribution;

    @Column(name = "employer_contribution", nullable = false)
    private BigDecimal employerContribution;

    @Column(name = "total_contribution", nullable = false)
    private BigDecimal totalContribution;


    public Contribution() {}

    public Contribution(SalaryDetail salaryDetail, BigDecimal employeeContribution,
                        BigDecimal employerContribution, BigDecimal totalContribution) {
        this.salaryDetail = salaryDetail;
        this.employeeContribution = employeeContribution;
        this.employerContribution = employerContribution;
        this.totalContribution = totalContribution;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public SalaryDetail getSalaryDetail() { return salaryDetail; }
    public void setSalaryDetail(SalaryDetail salaryDetail) { this.salaryDetail = salaryDetail; }

    public BigDecimal getEmployeeContribution() { return employeeContribution; }
    public void setEmployeeContribution(BigDecimal employeeContribution) { this.employeeContribution = employeeContribution; }

    public BigDecimal getEmployerContribution() { return employerContribution; }
    public void setEmployerContribution(BigDecimal employerContribution) { this.employerContribution = employerContribution; }

    public BigDecimal getTotalContribution() { return totalContribution; }
    public void setTotalContribution(BigDecimal totalContribution) { this.totalContribution = totalContribution; }
}