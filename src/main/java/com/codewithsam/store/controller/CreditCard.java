package com.codewithsam.store.controller;

public class CreditCard implements Payment{
    int totmoney=0;
    @Override
    public void processPayment(double m){
        totmoney+=m;
    }

    @Override
    public void getmonthlyinfo(int userId) {

    }
}
