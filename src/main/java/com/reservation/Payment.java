package com.reservation;

public class Payment {

    private double amount;
    

    public Payment(double amount) {
        if(amount <= 0){
    throw new IllegalArgumentException("Payment amount must be positive");
}
        this.amount = amount;
    }
    

    public void processPayment() {
        System.out.println("Payment processed: " + amount);
    }
}