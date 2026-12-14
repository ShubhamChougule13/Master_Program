package com.ipl;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class HQLDeletePlayer {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Query query = session.createQuery(
                "delete from Player where pid = :id"
        );

        query.setParameter("id", 11);

        int rows = query.executeUpdate();

        tx.commit();

        if (rows > 0) {
            System.out.println("Player deleted successfully!");
        } else {
            System.out.println("Player ID not found!");
        }

        session.close();
    }
}