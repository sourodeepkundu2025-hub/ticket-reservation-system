package com.reservation;

import org.junit.Test;
import static org.junit.Assert.*;

public class TicketTest {

    @Test
    public void testTicketCreation() {

        Passenger p = new Passenger("John",30,"Chennai");

        Ticket t = new Ticket(1,"A","B",p,500);

        assertNotNull(t);
    }

    @Test
    public void testPassengerCreation() {

        Passenger p = new Passenger("Alice",25,"Delhi");

        assertEquals("Alice", p.getName());
    }

    @Test
    public void testPaymentCreation() {

        Payment payment = new Payment(500);

        assertNotNull(payment);
    }

    @Test
    public void testTrainCreation() {

        Train train = new Train("Express","TR101");

        assertNotNull(train);
    }

    @Test
    public void testDatabaseConnection() {

        RailwayDatabase db = new RailwayDatabase(1,"Success");

        assertNotNull(db);
    }
}