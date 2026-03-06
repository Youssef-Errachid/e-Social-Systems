package com.esocial.esocialsystems.dao;

import com.esocial.esocialsystems.entities.SalaryDeclaration;
import com.esocial.esocialsystems.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class SalaryDeclarationDAO {

    public void save(SalaryDeclaration declaration) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(declaration);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            SalaryDeclaration declaration = em.find(SalaryDeclaration.class, id);
            if (declaration != null) em.remove(declaration);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public List<SalaryDeclaration> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT d FROM SalaryDeclaration d", SalaryDeclaration.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public SalaryDeclaration findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(SalaryDeclaration.class, id);
        } finally {
            em.close();
        }
    }

    public List<SalaryDeclaration> findByEmployer(Long employerId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT d FROM SalaryDeclaration d WHERE d.employer.id = :employerId",
                            SalaryDeclaration.class)
                    .setParameter("employerId", employerId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public boolean exists(Long employerId, int month, int year) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            Long count = em.createQuery(
                            "SELECT COUNT(d) FROM SalaryDeclaration d " +
                                    "WHERE d.employer.id = :employerId " +
                                    "AND d.declarationMonth = :month " +
                                    "AND d.declarationYear = :year", Long.class)
                    .setParameter("employerId", employerId)
                    .setParameter("month", month)
                    .setParameter("year", year)
                    .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }
}