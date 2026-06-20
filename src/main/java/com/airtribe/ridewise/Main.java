package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.Scanner;

public class Main {

    private static final RiderService riderService =
            new RiderService();

    private static final DriverService driverService =
            new DriverService();

    private static final RideMatchingStrategy matchingStrategy =
            new NearestDriverStrategy();

    private static final FareStrategy fareStrategy =
            new DefaultFareStrategy();

    private static final RideService rideService =
            new RideService(
                    matchingStrategy,
                    fareStrategy);

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("==================================");
            System.out.println(" Welcome to RideWise");
            System.out.println(" Ride Sharing Management System");
            System.out.println("==================================");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");
            System.out.print("Enter choice : ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    addRider(scanner);
                    break;

                case 2:
                    addDriver(scanner);
                    break;

                case 3:
                    viewAvailableDrivers();
                    break;

                case 4:
                    requestRide(scanner);
                    break;

                case 5:
                    completeRide(scanner);
                    break;

                case 6:
                    viewAllRides();
                    break;

                case 7:
                    System.out.println("Thank you for using RideWise.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addRider(Scanner scanner) {


        System.out.print("Enter Rider Name : ");
        scanner.nextLine();
        String name = scanner.nextLine();

        System.out.print("Enter Location : ");
        String location = scanner.nextLine();

        Rider rider =
                new Rider(
                        IdGenerator.generateId(),
                        name,
                        location);

        riderService.addRider(rider);

        System.out.println("Rider Added Successfully");
        System.out.println("Rider ID : "
                + rider.getId());
    }

    private static void addDriver(Scanner scanner) {

        System.out.print("Enter Driver Name : ");
        String name = scanner.next();

        System.out.print("Enter Driver Location : ");
        String location = scanner.next();

        Driver driver =
                new Driver(
                        IdGenerator.generateId(),
                        name,
                        location,
                        true);

        driverService.addDriver(driver);

        System.out.println("Driver Added Successfully");
        System.out.println("Driver ID : "
                + driver.getId());
    }

    private static void viewAvailableDrivers() {

        var drivers =
                driverService.getAvailableDrivers();

        if (drivers.isEmpty()) {

            System.out.println(
                    "No drivers available.");

            return;
        }

        drivers.forEach(System.out::println);
    }

    private static void requestRide(
            Scanner scanner) {

        System.out.print("Enter Rider ID : ");

        String riderId =
                scanner.next();

        Rider rider =
                riderService.getRider(riderId);

        if (rider == null) {

            System.out.println(
                    "Rider not found.");

            return;
        }

        System.out.print(
                "Enter Distance (KM) : ");

        double distance =
                scanner.nextDouble();

        try {

            Ride ride =
                    rideService.requestRide(
                            rider,
                            distance,
                            driverService
                                    .getAvailableDrivers());

            System.out.println(
                    "\nRide Booked Successfully");

            System.out.println(
                    "Ride ID : "
                            + ride.getId());

            System.out.println(
                    "Driver Assigned : "
                            + ride.getDriver()
                            .getName());

        } catch (NoDriverAvailableException e) {

            System.out.println(
                    "\nBooking Failed");

            System.out.println(
                    e.getMessage());
        }
    }

    private static void completeRide(
            Scanner scanner) {

        System.out.print(
                "Enter Ride ID : ");

        String rideId =
                scanner.next();

        Ride ride =
                rideService.getRideById(
                        rideId);

        if (ride == null) {

            System.out.println(
                    "Ride not found.");

            return;
        }

        FareReceipt receipt =
                rideService.completeRide(
                        ride);

        System.out.println(
                "\nRide Completed");

        System.out.println(
                receipt);
    }

    private static void viewAllRides() {

        rideService.displayAllRides();
    }
}