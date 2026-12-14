package com.ipl;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class CriteriaInsertPlayer {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        try {

            Player player = new Player(
                    10,
                    "Mohammad Siraj",
                    "RCB",
                    "Bowler",
                    250,
                    15,
                    190
            );

            session.save(player);

            tx.commit();

            System.out.println("Player inserted successfully!");

        } catch (Exception e) {

            tx.rollback();
            e.printStackTrace();

        } finally {
            session.close();
        }
    }
}