package com.tka;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ReadData {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        List<Product> list = ssn.createQuery(
                "FROM Product", Product.class).list();

        for (Product p : list) {

            System.out.println(p);

        }

        ssn.close();
        sf.close();
    }
}
