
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

        Employee e = ssn.get(Employee.class, 1);

        if (e != null) {

            e.setSalary(90000);

            ssn.update(e);

            System.out.println("Employee updated successfully!");

        } else {

            System.out.println("Employee not found!");

        }

        tx.commit();

        ssn.close();
        sf.close();
    }
}
