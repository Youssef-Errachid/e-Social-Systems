package com.esocial.esocialsystems.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "employers")
public class Employer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "sector_of_activity", nullable = false)
    private String sectorOfActivity;

    @OneToMany(mappedBy = "employer", fetch = FetchType.LAZY)
    private List<Employee> employees;

    @OneToMany(mappedBy = "employer", fetch = FetchType.LAZY)
    private List<SalaryDeclaration> salaryDeclarations;


    public Employer() {}

    public Employer(String companyName, String sectorOfActivity) {
        this.companyName = companyName;
        this.sectorOfActivity = sectorOfActivity;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getSectorOfActivity() { return sectorOfActivity; }
    public void setSectorOfActivity(String sectorOfActivity) { this.sectorOfActivity = sectorOfActivity; }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public List<SalaryDeclaration> getSalaryDeclarations() { return salaryDeclarations; }
    public void setSalaryDeclarations(List<SalaryDeclaration> salaryDeclarations) { this.salaryDeclarations = salaryDeclarations; }
}