package com.esocial.esocialsystems.dao;

import com.esocial.esocialsystems.entities.Employee;
import com.esocial.esocialsystems.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;

public class EmployeeDAO {


    public void save(Employee employee) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(employee);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void update(Employee employee) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(employee);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public List<Employee> findAll() {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
        } finally {
            em.close();
        }
    }


    public Employee findById(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Employee.class, id);
        } finally {
            em.close();
        }
    }


    public List<Employee> findByEmployer(Long employerId) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT e FROM Employee e WHERE e.employer.id = :employerId", Employee.class)
                    .setParameter("employerId", employerId)
                    .getResultList();
        } finally {
            em.close();
        }
    }


    public void updateSalary(Long employeeId, BigDecimal newSalary) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Employee employee = em.find(Employee.class, employeeId);
            if (employee != null) employee.setMonthlySalary(newSalary);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }


    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();

            // Step 1: Delete contributions linked to this employee's salary details
            em.createQuery(
                            "DELETE FROM Contribution c WHERE c.salaryDetail.employee.id = :id")
                    .setParameter("id", id)
                    .executeUpdate();

            // Step 2: Delete salary details linked to this employee
            em.createQuery(
                            "DELETE FROM SalaryDetail s WHERE s.employee.id = :id")
                    .setParameter("id", id)
                    .executeUpdate();

            // Step 3: Delete the employee
            Employee employee = em.find(Employee.class, id);
            if (employee != null) em.remove(employee);

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}