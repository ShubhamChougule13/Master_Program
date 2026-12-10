package com.tka;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteData {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        Transaction tx = ssn.beginTransaction();

        Employee e = ssn.get(Employee.class, 2);

        if (e != null) {

            ssn.delete(e);

            System.out.println("Employee deleted successfully!");

        } else {

            System.out.println("Employee not found!");

        }

        tx.commit();

        ssn.close();
        sf.close();
    }
}
