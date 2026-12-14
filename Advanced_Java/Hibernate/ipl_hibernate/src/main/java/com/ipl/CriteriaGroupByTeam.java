package com.ipl;

import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.ProjectionList;

public class CriteriaGroupByTeam {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        ProjectionList projectionList =
                Projections.projectionList();

        projectionList.add(Projections.groupProperty("teamName"));
        projectionList.add(Projections.count("pid"));

        criteria.setProjection(projectionList);

        List<Object[]> results = criteria.list();

        for (Object[] row : results) {
            System.out.println(
                "Team: " + row[0] +
                " | Total Players: " + row[1]
            );
        }

        session.close();
    }
}