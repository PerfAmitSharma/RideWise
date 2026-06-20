package com.airtribe.ridewise.model;

import java.time.LocalDateTime;

public class FareReceipt {

    private String rideId;
    private double amount;
    private LocalDateTime generatedAt;

    public FareReceipt(String rideId,
                       double amount) {

        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Ride Id : " + rideId +
                "\nAmount : " + amount +
                "\nGenerated At : " + generatedAt;
    }
}