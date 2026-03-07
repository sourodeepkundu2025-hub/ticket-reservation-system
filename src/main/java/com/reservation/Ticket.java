package com.reservation;

public class Ticket {

    private int ticketNo;
    private String startingLocation;
    private String destinationLocation;
    private Passenger passenger;
    private double paymentAmount;

    // new field (does not affect other classes)
    private String status;

    public Ticket(int ticketNo, String start, String dest, Passenger passenger, double amount) {
        this.ticketNo = ticketNo;
        this.startingLocation = start;
        this.destinationLocation = dest;
        this.passenger = passenger;
        this.paymentAmount = amount;
        this.status = "BOOKED";
    }

    public void showTicketDetails() {
        System.out.println("Ticket No: " + ticketNo);
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("From: " + startingLocation);
        System.out.println("To: " + destinationLocation);
        System.out.println("Amount: " + paymentAmount);
        System.out.println("Status: " + status);
    }

    public void cancelTicket() {
        status = "CANCELLED";
        System.out.println("Ticket cancelled successfully.");
    }

    // additional helper method (optional use)
    public void printSummary() {
        System.out.println("Ticket " + ticketNo + " for " + passenger.getName() + " is currently " + status);
    }
}