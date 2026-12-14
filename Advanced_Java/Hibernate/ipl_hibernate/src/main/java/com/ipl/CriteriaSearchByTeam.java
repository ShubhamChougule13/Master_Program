package com.ipl;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

public class CriteriaSearchByTeam {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.add(
                Restrictions.eq("teamName", "CSK")
        );

        List<Player> players = criteria.list();

        if (players.isEmpty()) {
            System.out.println("No players found!");
        } else {
            for (Player p : players) {
                System.out.println(p);
            }
        }

        session.close();
    }
}