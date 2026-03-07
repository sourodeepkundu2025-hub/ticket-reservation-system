package com.reservation;

public class Payment {

    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public void processPayment(String passengerName) {
        System.out.println("Payment of " + amount + " processed for " + passengerName);
    }
}