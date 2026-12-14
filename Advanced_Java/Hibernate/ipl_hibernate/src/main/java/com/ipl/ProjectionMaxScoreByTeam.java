package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class ProjectionMaxScoreByTeam {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        
        criteria.add(
            Restrictions.eq("teamName", "CSK")
        );

        criteria.setProjection(
            Projections.max("score")
        );

        Integer maxScore = (Integer) criteria.uniqueResult();

        System.out.println(
            "Highest CSK Player Score: " + maxScore
        );

        session.close();
    }
}