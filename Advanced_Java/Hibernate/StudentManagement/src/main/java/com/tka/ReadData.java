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

        List<Student> list = ssn.createQuery(
                "FROM Student", Student.class).list();

        for (Student s : list) {

            System.out.println(s);

        }

        ssn.close();
        sf.close();
    }
}
