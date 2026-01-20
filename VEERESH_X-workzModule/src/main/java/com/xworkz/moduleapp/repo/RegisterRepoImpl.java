package com.xworkz.moduleapp.repo;

import com.xworkz.moduleapp.entity.RegisterEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Query;

@Repository
public class RegisterRepoImpl implements RegisterRepo {

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Override
    public boolean save(RegisterEntity registerEntity) {
        EntityManager em = entityManagerFactory.createEntityManager();
        em.getTransaction().begin();
        em.persist(registerEntity);
        em.getTransaction().commit();
        em.close();
        return true;

    }

    @Override
    public RegisterEntity EmailAndPhoneCheck(String email, String phone) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            Query query = em.createNamedQuery("EmailAndPhoneCheck");
            query.setParameter("email", email);
            query.setParameter("phone", phone);
            return (RegisterEntity) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }


    @Override
    public RegisterEntity findByEmail(String email) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            Query query = em.createNamedQuery("findByEmail");
            query.setParameter("email", email);
            return (RegisterEntity) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public String checkUser(String email) {
        String password = "";
        try {
            EntityManager entityManager = entityManagerFactory.createEntityManager();
            Query query = entityManager.createNamedQuery("checkUserExists");
            query.setParameter("email", email);
            password = (String) query.getSingleResult();
            return password;
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public void updateCount(String email) {
        try {
            EntityManager entityManager = entityManagerFactory.createEntityManager();
            entityManager.getTransaction().begin();
            Query query = entityManager.createNamedQuery("updateCount");
            query.setParameter("eMail", email);
            query.executeUpdate();
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getCount(String email) {
        int count = 0;
        try {
            EntityManager entityManager = entityManagerFactory.createEntityManager();
            Query query = entityManager.createNamedQuery("getCount");
            count = (int) query.setParameter("eMail", email).getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    @Override
    public void setCountToZero(String email) {
        try {
            EntityManager entityManager = entityManagerFactory.createEntityManager();
            entityManager.getTransaction().begin();
            Query query = entityManager.createNamedQuery("setCountToZero");
            query.setParameter("eMail", email);
            query.executeUpdate();
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

