
package com.tka;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;



public class SelectData {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session ssn = sf.openSession();

        CriteriaBuilder cb = ssn.getCriteriaBuilder();

        CriteriaQuery<FoodItem> cq = cb.createQuery(FoodItem.class);

        Root<FoodItem> root = cq.from(FoodItem.class);

        cq.select(root);

        List<FoodItem> menucard = ssn.createQuery(cq).getResultList();

        System.out.println("===== ZOMATO MENU =====");

        menucard.forEach(System.out::println);

        ssn.close();
        sf.close();
    }
}
