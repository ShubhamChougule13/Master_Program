package com.ipl;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class HQLInsertPlayer {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Player player = new Player(
                 13,
                "Shubhaman Gill",
                "GT",
                "Batsman",
                5200,
                60,
                0
        );

        session.save(player);

        tx.commit();

        System.out.println("Player inserted successfully!");

        session.close();
    }
}