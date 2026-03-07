package com.reservation;

public class Ticket {

    private int ticketNo;
    private String startingLocation;
    private String destinationLocation;
    private String passengerNo;
    private double paymentAmount;

    public Ticket(int ticketNo, String start, String dest, String passengerNo, double amount) {
        this.ticketNo = ticketNo;
        this.startingLocation = start;
        this.destinationLocation = dest;
        this.passengerNo = passengerNo;
        this.paymentAmount = amount;
    }

    public void cancelTicket() {
        System.out.println("Ticket cancelled successfully.");
    }
}