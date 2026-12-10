package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateData {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        Transaction tx = ssn.beginTransaction();

        Product p = ssn.get(Product.class, 1);

        if (p != null) {

            p.setPrice(70000);

            System.out.println("Product updated successfully!");

        } else {

            System.out.println("Product not found!");

        }

        tx.commit();

        ssn.close();
        sf.close();
    }
}
