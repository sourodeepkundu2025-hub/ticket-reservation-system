package com.reservation;

public class Payment {

    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public void processPayment() {
        System.out.println("Payment processed: " + amount);
    }
}