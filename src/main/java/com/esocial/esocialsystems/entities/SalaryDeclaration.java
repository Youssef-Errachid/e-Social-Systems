package com.esocial.esocialsystems.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(
        name = "salary_declarations",
        uniqueConstraints = @UniqueConstraint(columnNames = {"employer_id", "declaration_month", "declaration_year"})
)
public class SalaryDeclaration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employer_id", nullable = false)
    private Employer employer;

    @Column(name = "declaration_month", nullable = false)
    private int declarationMonth;

    @Column(name = "declaration_year", nullable = false)
    private int declarationYear;

    @Column(name = "declaration_date", nullable = false)
    private LocalDate declarationDate;

    @OneToMany(mappedBy = "salaryDeclaration", fetch = FetchType.LAZY)
    private List<SalaryDetail> salaryDetails;


    public SalaryDeclaration() {}

    public SalaryDeclaration(Employer employer, int declarationMonth, int declarationYear, LocalDate declarationDate) {
        this.employer = employer;
        this.declarationMonth = declarationMonth;
        this.declarationYear = declarationYear;
        this.declarationDate = declarationDate;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Employer getEmployer() { return employer; }
    public void setEmployer(Employer employer) { this.employer = employer; }

    public int getDeclarationMonth() { return declarationMonth; }
    public void setDeclarationMonth(int declarationMonth) { this.declarationMonth = declarationMonth; }

    public int getDeclarationYear() { return declarationYear; }
    public void setDeclarationYear(int declarationYear) { this.declarationYear = declarationYear; }

    public LocalDate getDeclarationDate() { return declarationDate; }
    public void setDeclarationDate(LocalDate declarationDate) { this.declarationDate = declarationDate; }

    public List<SalaryDetail> getSalaryDetails() { return salaryDetails; }
    public void setSalaryDetails(List<SalaryDetail> salaryDetails) { this.salaryDetails = salaryDetails; }
}