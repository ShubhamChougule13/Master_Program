package com.ipl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

public class ProjectionSelectNameAndScore {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        ProjectionList projectionList =
                Projections.projectionList();

        projectionList.add(Projections.property("name"));
        projectionList.add(Projections.property("score"));

        criteria.setProjection(projectionList);

        List<Object[]> players = criteria.list();

        for (Object[] player : players) {

            System.out.println(
                "Name: " + player[0] +
                " | Score: " + player[1]
            );
        }

        session.close();
    }
}