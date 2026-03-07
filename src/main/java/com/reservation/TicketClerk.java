package com.reservation;

public class TicketClerk {

    private String name;
    private String location;

    public TicketClerk(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public void reserveSeat() {
        System.out.println("Ticket clerk reserving seat.");
    }

    public void cancelTicket() {
        System.out.println("Ticket cancelled by clerk.");
    }

    public void receivePayment() {
        System.out.println("Payment received by clerk.");
    }
}