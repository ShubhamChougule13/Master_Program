package com.ipl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;

public class CriteriaSelectAll {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        List<Player> players = criteria.list();

        for (Player p : players) {
            System.out.println(p);
        }

        session.close();
    }
}