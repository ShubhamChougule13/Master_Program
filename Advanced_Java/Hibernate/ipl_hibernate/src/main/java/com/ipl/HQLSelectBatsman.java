package com.ipl;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLSelectBatsman {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Query<Player> query = session.createQuery(
                "from Player where category = :cat",
                Player.class
        );

        query.setParameter("cat", "Batsman");

        List<Player> players = query.list();

        for (Player p : players) {
            System.out.println(p);
        }

        session.close();
    }
}