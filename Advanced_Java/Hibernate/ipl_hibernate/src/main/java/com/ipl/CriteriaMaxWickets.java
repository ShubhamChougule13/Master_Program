package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;

public class CriteriaMaxWickets {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.setProjection(
                Projections.max("wickets")
        );

        Integer maxWickets = (Integer) criteria.uniqueResult();

        System.out.println("Maximum Wickets: " + maxWickets);

        session.close();
    }
}