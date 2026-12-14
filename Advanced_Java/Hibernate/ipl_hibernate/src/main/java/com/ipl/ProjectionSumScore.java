package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;

public class ProjectionSumScore {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.setProjection(
            Projections.sum("score")
        );

        Number totalScore = (Number) criteria.uniqueResult();

        System.out.println(
            "Total Score: " + totalScore
        );

        session.close();
    }
}