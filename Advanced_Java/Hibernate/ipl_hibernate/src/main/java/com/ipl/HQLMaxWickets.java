package com.ipl;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLMaxWickets {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Query<Integer> query = session.createQuery(
                "select max(wickets) from Player",
                Integer.class
        );

        Integer maxWickets = query.uniqueResult();

        System.out.println("Maximum Wickets: " + maxWickets);

        session.close();
    }
}