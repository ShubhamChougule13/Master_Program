package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertData {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        Transaction tx = ssn.beginTransaction();

        Product p1 = new Product(1, "Laptop", "Electronics", 65000);
        Product p2 = new Product(2, "Mobile", "Electronics", 25000);
        Product p3 = new Product(3, "Keyboard", "Accessories", 1500);

        ssn.save(p1);
        ssn.save(p2);
        ssn.save(p3);

        tx.commit();

        System.out.println("Product records inserted successfully!");

        ssn.close();
        sf.close();
    }
}
