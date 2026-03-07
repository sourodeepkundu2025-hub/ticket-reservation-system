package com.reservation;

public class Main {

    public static void main(String[] args) {

        Passenger passenger = new Passenger("John", 30, "Chennai");

        passenger.searchTrains();
        passenger.viewSchedule();
        passenger.reserveSeat();
        passenger.purchaseTicket();

        Train train = new Train("Express", "TR101");
        train.showTrainDetails();

        Ticket ticket = new Ticket(1001, "Chennai", "Bangalore", "P101", 500);

        Payment payment = new Payment(500);
        payment.processPayment();

        TicketClerk clerk = new TicketClerk("Ravi", "Station A");
        clerk.reserveSeat();

        RailwayDatabase db = new RailwayDatabase(1, "Success");
        db.connectDatabase();
    }
}