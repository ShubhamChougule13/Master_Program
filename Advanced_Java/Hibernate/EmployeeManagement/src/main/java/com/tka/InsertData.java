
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

        Employee e1 = new Employee(1, "Shubham", "Developer", 77000);
        ssn.save(e1);
        Employee e2 = new Employee(2, "Amit", "Hr", 45000);
        ssn.save(e2);
        Employee e3 = new Employee(3, "Rahul", "Manager", 85000);
        ssn.save(e3);

        tx.commit();

        System.out.println("Employee records inserted successfully!");

        ssn.close();
        sf.close();
    }
}
