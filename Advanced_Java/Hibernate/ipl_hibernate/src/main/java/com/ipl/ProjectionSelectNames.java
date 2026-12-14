package com.ipl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;

public class ProjectionSelectNames {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.setProjection(
            Projections.property("name")
        );

        List<String> names = criteria.list();

        for (String name : names) {
            System.out.println(name);
        }

        session.close();
    }
}