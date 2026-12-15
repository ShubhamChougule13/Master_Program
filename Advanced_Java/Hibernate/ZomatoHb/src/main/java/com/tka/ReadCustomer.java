
package com.tka;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ReadCustomer {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        List<Customer> customers = ssn.createCriteria(Customer.class).list();

        for (Customer customer : customers) {

            System.out.println("Customer ID: " + customer.getCid());
            System.out.println("Customer Name: " + customer.getName());
            System.out.println("Mobile: " + customer.getMob());

            double total = 0;

            System.out.println("Ordered Food Items:");

            for (FoodItem foodItem : customer.getOrderList()) {

                System.out.println("Food ID: " + foodItem.getFid());
                System.out.println("Food Name: " + foodItem.getProductname());
                System.out.println("Cost: " + foodItem.getCost());

                total = total + foodItem.getCost();
            }

            System.out.println("Total Bill: " + total);
            System.out.println("--------------------------------");
        }

        ssn.close();
        sf.close();
    }
}
