package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;

public class ProjectionCountPlayers {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.setProjection(
            Projections.count("pid")
        );

        Long totalPlayers = (Long) criteria.uniqueResult();

        System.out.println("Total Players: " + totalPlayers);

        session.close();
    }
}