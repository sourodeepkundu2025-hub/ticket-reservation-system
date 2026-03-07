package com.reservation;

public class Train {

    private String model;
    private String trainId;
    private int capacity; // new feature field

    public Train(String model, String trainId) {
        this.model = model;
        this.trainId = trainId;
        this.capacity = 0; // default value
    }

    // new constructor for feature branch
    public Train(String model, String trainId, int capacity) {
        this.model = model;
        this.trainId = trainId;
        this.capacity = capacity;
    }

    public void showTrainDetails() {
        System.out.println("Train Model: " + model);
        System.out.println("Train ID: " + trainId);
        System.out.println("Train Capacity: " + capacity);
    }
}