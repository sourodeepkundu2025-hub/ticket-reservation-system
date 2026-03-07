package com.reservation;

public class Train {

    private String model;
    private String trainId;

    public Train(String model, String trainId) {
        this.model = model;
        this.trainId = trainId;
    }

    public void showTrainDetails() {
        System.out.println("Train Model: " + model);
        System.out.println("Train ID: " + trainId);
    }
}