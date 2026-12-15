
package com.tka;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ProductEntriesMain {

    public static void main(String[] args) {

        List<FoodItem> menucard = new ArrayList<>();

        menucard.add(new FoodItem(1, "Pizza", 170.00));
        menucard.add(new FoodItem(2, "Burger", 120.00));
        menucard.add(new FoodItem(3, "Sandwich", 90.00));
        menucard.add(new FoodItem(4, "Pasta", 150.00));
        menucard.add(new FoodItem(5, "French Fries", 80.00));
        menucard.add(new FoodItem(6, "Cold Coffee", 110.00));
        menucard.add(new FoodItem(7, "Manchurian", 140.00));
        menucard.add(new FoodItem(8, "Paneer Pizza", 220.00));
        menucard.add(new FoodItem(9, "Veg Biryani", 180.00));
        menucard.add(new FoodItem(10, "Ice Cream", 70.00));

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        Transaction tx = ssn.beginTransaction();

        for (FoodItem foodItem : menucard) {
            ssn.persist(foodItem);
        }

        tx.commit();

        ssn.close();
        sf.close();

        System.out.println("10 Food Items Inserted Successfully!");
    }
}
