package com.esocial.esocialsystems.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(
        name = "salary_detail",
        uniqueConstraints = @UniqueConstraint(columnNames = {"declaration_id", "employee_id"})
)
public class SalaryDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "declaration_id", nullable = false)
    private SalaryDeclaration salaryDeclaration;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "declared_salary", nullable = false)
    private BigDecimal declaredSalary;

    @OneToOne(mappedBy = "salaryDetail", fetch = FetchType.LAZY)
    private Contribution contribution;


    public SalaryDetail() {}

    public SalaryDetail(SalaryDeclaration salaryDeclaration, Employee employee, BigDecimal declaredSalary) {
        this.salaryDeclaration = salaryDeclaration;
        this.employee = employee;
        this.declaredSalary = declaredSalary;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public SalaryDeclaration getSalaryDeclaration() { return salaryDeclaration; }
    public void setSalaryDeclaration(SalaryDeclaration salaryDeclaration) { this.salaryDeclaration = salaryDeclaration; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public BigDecimal getDeclaredSalary() { return declaredSalary; }
    public void setDeclaredSalary(BigDecimal declaredSalary) { this.declaredSalary = declaredSalary; }

    public Contribution getContribution() { return contribution; }
    public void setContribution(Contribution contribution) { this.contribution = contribution; }
}