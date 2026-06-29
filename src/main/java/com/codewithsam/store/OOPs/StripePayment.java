package com.codewithsam.store.OOPs;

public class StripePayment implements PaymentService{

    @Override
    public void processPayment(int amount) {
        System.out.println("Stripe");
        System.out.println("Amount Processing: "+amount);
    }
}
