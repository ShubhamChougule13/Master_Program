package com.ipl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

public class CriteriaSelectBatsman {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.add(
                Restrictions.eq("category", "Batsman")
        );

        List<Player> players = criteria.list();

        for (Player p : players) {
            System.out.println(p);
        }

        session.close();
    }
}