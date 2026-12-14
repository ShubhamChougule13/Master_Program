package com.ipl;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLSearchByTeam {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Query<Player> query = session.createQuery(
                "from Player where teamName = :team",
                Player.class
        );

        query.setParameter("team", "CSK");

        List<Player> players = query.list();

        if (players.isEmpty()) {
            System.out.println("No players found for this team!");
        } else {
            for (Player p : players) {
                System.out.println(p);
            }
        }

        session.close();
    }
}