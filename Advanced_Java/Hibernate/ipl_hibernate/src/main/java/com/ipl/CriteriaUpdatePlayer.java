package com.ipl;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

public class CriteriaUpdatePlayer {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Criteria criteria = session.createCriteria(Player.class);

        criteria.add(Restrictions.eq("pid", 1));

        Player player = (Player) criteria.uniqueResult();

        if (player != null) {

            player.setName("Virat Kohli");
            player.setTeamName("RCB");
            player.setCategory("Batsman");
            player.setScore(12650);
            player.setCatches(15);
            player.setWickets(2);

            tx.commit();

            System.out.println("All player details updated successfully!");

        } else {

            tx.rollback();

            System.out.println("Player not found!");
        }

        session.close();
    }
}