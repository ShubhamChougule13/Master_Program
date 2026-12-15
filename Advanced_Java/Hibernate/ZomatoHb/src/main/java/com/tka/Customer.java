
package com.tka;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Customer {

    @Id
    int cid;

    String name;

    String mob;

    @ManyToMany
    List<FoodItem> orderList;

    public Customer() {

    }

    public Customer(int cid, String name, String mob, List<FoodItem> orderList) {
        this.cid = cid;
        this.name = name;
        this.mob = mob;
        this.orderList = orderList;
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMob() {
        return mob;
    }

    public void setMob(String mob) {
        this.mob = mob;
    }

    public List<FoodItem> getOrderList() {
        return orderList;
    }

    public void setOrderList(List<FoodItem> orderList) {
        this.orderList = orderList;
    }

    @Override
    public String toString() {
        return "Customer [cid=" + cid + ", name=" + name
                + ", mob=" + mob + ", orderList=" + orderList + "]";
    }
}
