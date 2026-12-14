package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class ProjectionAverageScoreOfBatsmen {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.add(
            Restrictions.eq("category", "Batsman")
        );

        criteria.setProjection(
            Projections.avg("score")
        );

        Number averageScore = (Number) criteria.uniqueResult();

        System.out.println(
            "Average Score of Batsmen: " + averageScore
        );

        session.close();
    }
}