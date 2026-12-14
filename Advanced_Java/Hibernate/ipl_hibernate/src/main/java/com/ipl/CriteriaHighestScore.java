package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;

public class CriteriaHighestScore {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.setProjection(
                Projections.max("score")
        );

        Integer highestScore = (Integer) criteria.uniqueResult();

        System.out.println("Highest Score: " + highestScore);

        session.close();
    }
}