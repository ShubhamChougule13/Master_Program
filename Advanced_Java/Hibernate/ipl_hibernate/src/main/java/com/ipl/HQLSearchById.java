package com.ipl;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLSearchById {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Query<Player> query = session.createQuery(
                "from Player where pid = :id",
                Player.class
        );

        query.setParameter("id", 1);

        Player player = query.uniqueResult();

        if (player != null) {
            System.out.println(player);
        } else {
            System.out.println("Player not found!");
        }

        session.close();
    }
}