package com.order;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name="orders")
public class Order{
    @Id
    private int id;
    private String customer;
    private String product;
    private double amount;
    public Order(){}
    public Order(int id, String customer, String product, double amount){
        this.id=id;
        this.customer=customer;
        this.product=product;
        this.amount=amount;
    }
    public int getId() {
        return id;
    }
    public String getCustomer() {
        return customer;
    }
    public String getProduct() {
        return product;
    }
    public double getAmount() {
        return amount;
    }
}