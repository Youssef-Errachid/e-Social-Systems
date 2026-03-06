package com.esocial.esocialsystems.dao;

import com.esocial.esocialsystems.entities.Contribution;
import com.esocial.esocialsystems.entities.SalaryDetail;
import com.esocial.esocialsystems.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;

public class ContributionDAO {

    private static final BigDecimal EMPLOYEE_RATE = new BigDecimal("0.0448");
    private static final BigDecimal EMPLOYER_RATE = new BigDecimal("0.1789");
    private static final BigDecimal SALARY_CAP    = new BigDecimal("6000.00");


    public void calculateAndSave(SalaryDetail salaryDetail) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();


            BigDecimal baseSalary = salaryDetail.getDeclaredSalary()
                    .min(SALARY_CAP);

            BigDecimal employeeContribution = baseSalary.multiply(EMPLOYEE_RATE)
                    .setScale(2, BigDecimal.ROUND_HALF_UP);
            BigDecimal employerContribution = baseSalary.multiply(EMPLOYER_RATE)
                    .setScale(2, BigDecimal.ROUND_HALF_UP);
            BigDecimal totalContribution = employeeContribution.add(employerContribution);

            Contribution contribution = new Contribution(
                    salaryDetail,
                    employeeContribution,
                    employerContribution,
                    totalContribution
            );

            em.persist(contribution);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }


    public List<Contribution> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT c FROM Contribution c", Contribution.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public BigDecimal getTotalByEmployer(Long employerId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT SUM(c.totalContribution) FROM Contribution c " +
                                    "WHERE c.salaryDetail.salaryDeclaration.employer.id = :employerId",
                            BigDecimal.class)
                    .setParameter("employerId", employerId)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }

    public List<Contribution> findByEmployee(Long employeeId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT c FROM Contribution c " +
                                    "WHERE c.salaryDetail.employee.id = :employeeId",
                            Contribution.class)
                    .setParameter("employeeId", employeeId)
                    .getResultList();
        } finally {
            em.close();
        }
    }


    public Long getMonthsDeclaredByEmployee(Long employeeId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT COUNT(c) FROM Contribution c " +
                                    "WHERE c.salaryDetail.employee.id = :employeeId",
                            Long.class)
                    .setParameter("employeeId", employeeId)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }
}


