package com.reservation;

public class Payment {

    private double amount;
    private String paymentMethod;   // new feature field

    public Payment(double amount) {
        this.amount = amount;
        this.paymentMethod = "Not Specified";
    }

    // new constructor for feature branch
    public Payment(double amount, String paymentMethod) {
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public void processPayment(String passengerName) {
        System.out.println("Payment of " + amount + " processed for " + passengerName);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Payment Status: SUCCESS");
    }
}