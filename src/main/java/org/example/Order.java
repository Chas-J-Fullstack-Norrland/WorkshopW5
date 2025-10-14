package org.example;

public class Order {
    int orderid;
    int customerid;
    Double amount;


    public Order(int orderid, int customerid, Double amount) {
        this.orderid = orderid;
        this.customerid = customerid;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderid=" + orderid +
                ", customerid=" + customerid +
                ", amount=" + amount +
                '}';
    }
}
