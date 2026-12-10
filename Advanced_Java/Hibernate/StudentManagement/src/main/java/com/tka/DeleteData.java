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

        Student s = ssn.get(Student.class, 2);

        if (s != null) {

            ssn.delete(s);

            System.out.println("Student deleted successfully!");

        } else {

            System.out.println("Student not found!");

        }

        tx.commit();

        ssn.close();
        sf.close();
    }
}
