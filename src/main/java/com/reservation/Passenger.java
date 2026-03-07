package com.reservation;

public class Passenger {

    private String passengerId;
    private String name;
    private int age;
    private String address;

    public Passenger(String passengerId, String name, int age, String address) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void viewPassengerDetails() {
        System.out.println("Passenger ID: " + passengerId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }

    public void searchTrains() {
        System.out.println(name + " is searching available trains...");
    }

    public void viewSchedule() {
        System.out.println(name + " is viewing train schedule...");
    }

    public void reserveSeat() {
        System.out.println(name + " reserved a seat successfully.");
    }

    public void purchaseTicket() {
        System.out.println(name + " purchased a ticket.");
    }

    public void cancelTicket() {
        System.out.println(name + " cancelled the ticket.");
    }

    public void makePayment() {
        System.out.println(name + " is processing payment...");
    }

    public String getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }
}