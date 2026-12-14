package com.ipl;

import org.hibernate.Session;

public class TestConnection {

    public static void main(String[] args) {

        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory()
                                   .openSession();

            System.out.println("Hibernate Connected Successfully!");

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (session != null) {
                session.close();
            }

            HibernateUtil.getSessionFactory().close();
        }
    }
}