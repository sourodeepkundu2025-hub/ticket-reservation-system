package com.reservation;

public class Ticket {

    private int ticketNo;
    private String startingLocation;
    private String destinationLocation;
    private Passenger passenger;
    private double paymentAmount;

    // Constructor with Passenger object
    public Ticket(int ticketNo, String start, String dest, Passenger passenger, double amount) {
        this.ticketNo = ticketNo;
        this.startingLocation = start;
        this.destinationLocation = dest;
        this.passenger = passenger;
        this.paymentAmount = amount;
    }

    // Optional second constructor if some parts of code use passenger name
    public Ticket(int ticketNo, String start, String dest, String passengerName, double amount) {
        this.ticketNo = ticketNo;
        this.startingLocation = start;
        this.destinationLocation = dest;
        this.passenger = new Passenger(passengerName, 0, "Unknown");
        this.paymentAmount = amount;
    }

    public void showTicketDetails() {
        System.out.println("Ticket No: " + ticketNo);
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("From: " + startingLocation);
        System.out.println("To: " + destinationLocation);
        System.out.println("Amount: " + paymentAmount);
    }

    public void cancelTicket() {
        System.out.println("Ticket cancelled successfully.");
    }
}