package com.esocial.esocialsystems.dao;

import com.esocial.esocialsystems.entities.Employer;
import com.esocial.esocialsystems.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class EmployerDAO {


    public void save(Employer employer) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(employer);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }


    public List<Employer> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT e FROM Employer e", Employer.class).getResultList();
        } finally {
            em.close();
        }
    }


    public Employer findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Employer.class, id);
        } finally {
            em.close();
        }
    }


    public void update(Employer employer) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(employer);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();

            List<Long> declarationIds = em.createQuery(
                            "SELECT d.id FROM SalaryDeclaration d WHERE d.employer.id = :id", Long.class)
                    .setParameter("id", id)
                    .getResultList();

            if (!declarationIds.isEmpty()) {

                List<Long> salaryDetailIds = em.createQuery(
                                "SELECT s.id FROM SalaryDetail s WHERE s.salaryDeclaration.id IN :declarationIds", Long.class)
                        .setParameter("declarationIds", declarationIds)
                        .getResultList();

                if (!salaryDetailIds.isEmpty()) {
                    em.createQuery(
                                    "DELETE FROM Contribution c WHERE c.salaryDetail.id IN :salaryDetailIds")
                            .setParameter("salaryDetailIds", salaryDetailIds)
                            .executeUpdate();

                    em.createQuery(
                                    "DELETE FROM SalaryDetail s WHERE s.id IN :salaryDetailIds")
                            .setParameter("salaryDetailIds", salaryDetailIds)
                            .executeUpdate();
                }

                em.createQuery(
                                "DELETE FROM SalaryDeclaration d WHERE d.id IN :declarationIds")
                        .setParameter("declarationIds", declarationIds)
                        .executeUpdate();
            }

            em.createQuery(
                            "DELETE FROM Employee e WHERE e.employer.id = :id")
                    .setParameter("id", id)
                    .executeUpdate();

            Employer employer = em.find(Employer.class, id);
            if (employer != null) em.remove(employer);

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}