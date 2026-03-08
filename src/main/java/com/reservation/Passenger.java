package com.reservation;

public class Passenger {

    private String name;
    private int age;
    private String address;

    public Passenger(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void searchTrains() {
        System.out.println("Searching available trains...");
    }

    public void viewSchedule() {
        System.out.println("Viewing train schedule...");
    }

    public void reserveSeat() {
        System.out.println("Seat reserved successfully.");
    }

    public void purchaseTicket() {
        System.out.println("Ticket purchased.");
    }

    public void cancelTicket() {
        System.out.println("Ticket cancelled.");
    }

    public void makePayment() {
        System.out.println("Processing payment...");
    }

    Object getName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}