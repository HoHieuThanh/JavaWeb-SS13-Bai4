package com.pharmacy.repository;

import com.pharmacy.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines(LocalDate today) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "from Medicine m where m.expiryDate < :today";
        return session.createQuery(hql, Medicine.class)
                .setParameter("today", today)
                .getResultList();
    }
}
