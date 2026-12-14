package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class ProjectionSumWicketsOfCSKBowlers {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.add(
            Restrictions.and(
                Restrictions.eq("teamName", "CSK"),
                Restrictions.eq("category", "Bowler")
            )
        );

        criteria.setProjection(
            Projections.sum("wickets")
        );

        Number totalWickets = (Number) criteria.uniqueResult();

        System.out.println(
            "Total Wickets by CSK Bowlers: " + totalWickets
        );

        session.close();
    }
}