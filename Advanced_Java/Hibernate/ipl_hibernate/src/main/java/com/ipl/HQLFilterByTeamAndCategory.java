package com.ipl;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLFilterByTeamAndCategory {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Query<Player> query = session.createQuery(
                "from Player where teamName = :team " +
                "and category = :category",
                Player.class
        );

        query.setParameter("team", "CSK");
        query.setParameter("category", "Batsman");

        List<Player> players = query.list();

        if (players.isEmpty()) {
            System.out.println("No matching players found!");
        } else {
            for (Player p : players) {
                System.out.println(p);
            }
        }

        session.close();
    }
}