package com.reservation;

public class Main {

    public static void main(String[] args) {

        Passenger passenger = new Passenger("P101", "John", 30, "Chennai");

        passenger.viewPassengerDetails();
        passenger.searchTrains();
        passenger.viewSchedule();
        passenger.reserveSeat();
        passenger.purchaseTicket();

        Train train = new Train("Express", "TR101");
        train.showTrainDetails();

        Ticket ticket = new Ticket(1001, "Chennai", "Bangalore", passenger, 500);
        ticket.showTicketDetails();

        Payment payment = new Payment(500);
        payment.processPayment(passenger.getName());

        TicketClerk clerk = new TicketClerk("Ravi", "Station A");
        clerk.reserveSeat();

        RailwayDatabase db = new RailwayDatabase(1, "Success");
        db.connectDatabase();
    }
}