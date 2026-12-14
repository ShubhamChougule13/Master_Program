package com.ipl;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class HQLUpdateScore {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Query query = session.createQuery(
                "update Player set score = :score where pid = :id"
        );

        query.setParameter("score", 12000);
        query.setParameter("id", 1);

        int rows = query.executeUpdate();

        tx.commit();

        if (rows > 0) {
            System.out.println("Player score updated successfully!");
        } else {
            System.out.println("Player ID not found!");
        }

        session.close();
    }
}