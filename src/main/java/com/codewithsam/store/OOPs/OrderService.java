package com.codewithsam.store;

import org.springframework.core.annotation.Order;

public class OrderService {
    public final PaymentService ps;
    public OrderService(PaymentService ps){
        this.ps=ps;
    }
    public void placeOrder(int amount){
        ps.processPayment(amount);
    }

    static void main() {
        PaymentService p= new StripePayment();
        OrderService obj= new OrderService(p);
        obj.placeOrder(900);
    }
}
