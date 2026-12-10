package com.tka;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Product {

    @Id
    int pid;

    String name;
    String category;
    double price;

    public Product() {

    }

    public Product(int pid, String name, String category, double price) {
        this.pid = pid;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product [pid=" + pid + ", name=" + name
                + ", category=" + category + ", price=" + price + "]";
    }
}
