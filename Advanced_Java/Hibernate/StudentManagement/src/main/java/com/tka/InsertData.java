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

        Student s1 = new Student(1, "Shubham", "Java", 85.5);
        Student s2 = new Student(2, "Amit", "Python", 78.5);
        Student s3 = new Student(3, "Sneha", "React", 92.0);

        ssn.save(s1);
        ssn.save(s2);
        ssn.save(s3);

        tx.commit();

        System.out.println("Student records inserted successfully!");

        ssn.close();
        sf.close();
    }
}
