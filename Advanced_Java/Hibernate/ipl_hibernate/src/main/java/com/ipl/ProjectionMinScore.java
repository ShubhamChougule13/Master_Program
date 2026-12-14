package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;

public class ProjectionMinScore {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.setProjection(
            Projections.min("score")
        );

        Integer minScore = (Integer) criteria.uniqueResult();

        System.out.println("Lowest Score: " + minScore);

        session.close();
    }
}