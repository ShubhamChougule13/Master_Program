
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

        List<Employee> list = ssn.createQuery(
                "FROM Employee", Employee.class).list();

        for (Employee e : list) {

            System.out.println(e);

        }

        ssn.close();
        sf.close();
    }
}
