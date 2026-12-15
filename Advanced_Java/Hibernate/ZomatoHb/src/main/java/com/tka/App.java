
package com.tka;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        Transaction tx = ssn.beginTransaction();

        FoodItem f1 = ssn.get(FoodItem.class, 3);
        FoodItem f2 = ssn.get(FoodItem.class, 5);
        FoodItem f3 = ssn.get(FoodItem.class, 8);

        List<FoodItem> orderList = new ArrayList<>();

        orderList.add(f1);
        orderList.add(f2);
        orderList.add(f3);

        Customer c1 = new Customer(103, "Shubham", "9890032326", orderList);

        ssn.persist(c1);

        tx.commit();

        System.out.println("Customer Order Saved Successfully!");
        System.out.println(c1);

        double total = 0;

        for (FoodItem foodItem : orderList) {
            total = total + foodItem.getCost();
        }

        System.out.println("Total Bill: " + total);

        ssn.close();
        sf.close();
    }
}
