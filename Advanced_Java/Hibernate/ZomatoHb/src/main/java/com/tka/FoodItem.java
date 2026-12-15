
package com.tka;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class FoodItem {

    @Id
    int fid;

    String productname;

    double cost;

    public FoodItem() {

    }

    public FoodItem(int fid, String productname, double cost) {
        this.fid = fid;
        this.productname = productname;
        this.cost = cost;
    }

    public int getFid() {
        return fid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "FoodItem [fid=" + fid + ", productname=" + productname
                + ", cost=" + cost + "]";
    }
}
