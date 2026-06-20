package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class RideService {

    private final RideMatchingStrategy matchingStrategy;
    private final FareStrategy fareStrategy;

    private final List<Ride> rides;

    public RideService(RideMatchingStrategy matchingStrategy,
                       FareStrategy fareStrategy) {

        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
        this.rides = new ArrayList<>();
    }

    public Ride requestRide(Rider rider,
                            double distance,
                            List<Driver> availableDrivers) {

        Driver driver =
                matchingStrategy.findDriver(
                        rider,
                        availableDrivers);

        if (driver == null) {
            throw new NoDriverAvailableException(
                    "No driver available currently.");
        }

        Ride ride =
                new Ride(
                        IdGenerator.generateId(),
                        rider,
                        distance);

        ride.setDriver(driver);
        ride.setStatus(RideStatus.ASSIGNED);

        driver.setAvailable(false);

        rides.add(ride);

        return ride;
    }

    public FareReceipt completeRide(Ride ride) {

        if (ride == null) {
            throw new IllegalArgumentException(
                    "Ride not found.");
        }

        ride.setStatus(RideStatus.COMPLETED);

        if (ride.getDriver() != null) {
            ride.getDriver().setAvailable(true);
        }

        double fare =
                fareStrategy.calculateFare(ride);

        return new FareReceipt(
                ride.getId(),
                fare);
    }

    public Ride getRideById(String rideId) {

        for (Ride ride : rides) {

            if (ride.getId().equals(rideId)) {
                return ride;
            }
        }

        return null;
    }

    public List<Ride> getRides() {
        return rides;
    }

    public void displayAllRides() {

        if (rides.isEmpty()) {
            System.out.println("No rides found.");
            return;
        }

        for (Ride ride : rides) {

            System.out.println("--------------------------------");

            System.out.println("Ride ID : "
                    + ride.getId());

            System.out.println("Rider : "
                    + ride.getRider().getName());

            System.out.println("Driver : "
                    + (ride.getDriver() != null
                    ? ride.getDriver().getName()
                    : "Not Assigned"));

            System.out.println("Distance : "
                    + ride.getDistance());

            System.out.println("Status : "
                    + ride.getStatus());
        }
    }
}