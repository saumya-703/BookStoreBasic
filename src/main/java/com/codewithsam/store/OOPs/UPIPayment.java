package com.codewithsam.store;

public class UPIPayment implements PaymentService{
    @Override
    public void processPayment(int amount) {
        System.out.println("UPI Payment");
        System.out.println("Amount Processing: "+amount);
    }
}
