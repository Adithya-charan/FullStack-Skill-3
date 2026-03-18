package com.fsad.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(product);
        tx.commit();
        session.close();
    }
}
