package com.ipl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.MatchMode;

public class CriteriaNameStartsWithS {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.add(
            Restrictions.like("name", "S", MatchMode.START)
        );

        List<Player> players = criteria.list();

        for (Player p : players) {
            System.out.println(p);
        }

        session.close();
    }
}