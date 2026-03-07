package com.reservation;

public class RailwayDatabase {

    private int id;
    private String response;

    public RailwayDatabase(int id, String response) {
        this.id = id;
        this.response = response;
    }

    public void connectDatabase() {
        System.out.println("Connected to Railway Database.");
    }
}