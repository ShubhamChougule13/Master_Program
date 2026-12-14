package com.ipl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;

public class CriteriaTop5Players {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.addOrder(Order.desc("score"));

        criteria.setMaxResults(5);

        List<Player> players = criteria.list();

        for (Player p : players) {
            System.out.println(p);
        }

        session.close();
    }
}