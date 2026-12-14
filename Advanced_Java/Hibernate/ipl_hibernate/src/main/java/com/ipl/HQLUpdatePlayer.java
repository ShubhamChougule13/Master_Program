package com.ipl;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class HQLUpdatePlayer {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Query query = session.createQuery(
                "update Player set name = :name, " +
                "teamName = :team, " +
                "category = :category, " +
                "score = :score, " +
                "catches = :catches, " +
                "wickets = :wickets " +
                "where pid = :id"
        );

        query.setParameter("name", "Jasprit Bumrah");
        query.setParameter("team", "MI");
        query.setParameter("category", "Bowler");
        query.setParameter("score", 250);
        query.setParameter("catches", 30);
        query.setParameter("wickets", 190);
        query.setParameter("id", 3);

        int rows = query.executeUpdate();

        tx.commit();

        if (rows > 0) {
            System.out.println("Player details updated successfully!");
        } else {
            System.out.println("Player ID not found!");
        }

        session.close();
    }
}