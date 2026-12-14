package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;

public class ProjectionAverageScore {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.setProjection(
            Projections.avg("score")
        );

        Number averageScore = (Number) criteria.uniqueResult();

        System.out.println(
            "Average Score: " + averageScore.doubleValue()
        );

        session.close();
    }
}