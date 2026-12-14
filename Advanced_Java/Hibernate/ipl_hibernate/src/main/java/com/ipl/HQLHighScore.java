package com.ipl;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLHighScore {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Query<Integer> query = session.createQuery(
                "select max(score) from Player",
                Integer.class
        );

        Integer highestScore = query.uniqueResult();

        System.out.println("Highest Score: " + highestScore);

        session.close();
    }
}