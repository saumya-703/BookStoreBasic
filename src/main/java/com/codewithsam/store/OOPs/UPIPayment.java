package com.codewithsam.store.OOPs;

public class UPIPayment implements PaymentService{
    @Override
    public void processPayment(int amount) {
        System.out.println("UPI Payment");
        System.out.println("Amount Processing: "+amount);
    }
}
