package com.esocial.esocialsystems.dao;

import com.esocial.esocialsystems.entities.SalaryDetail;
import com.esocial.esocialsystems.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class SalaryDetailDAO {

    public void save(SalaryDetail salaryDetail) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(salaryDetail);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public List<SalaryDetail> findByDeclaration(Long declarationId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT s FROM SalaryDetail s WHERE s.salaryDeclaration.id = :declarationId",
                            SalaryDetail.class)
                    .setParameter("declarationId", declarationId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public SalaryDetail findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(SalaryDetail.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            SalaryDetail detail = em.find(SalaryDetail.class, id);
            if (detail != null) em.remove(detail);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}