package com.klef.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class HQLDao 
{

    // Insert Payment
    public void insertPayment(Payment p)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(p);

        tx.commit();
        session.close();

        System.out.println("Payment Inserted");
    }

    // Delete Payment using HQL
    public void deletePayment(int id)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        String hql = "delete from Payment where id=:pid";

        Query q = session.createQuery(hql);
        q.setParameter("pid", id);

        q.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Payment Deleted");
    }
}