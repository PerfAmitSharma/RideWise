# RideWise

A console-based Ride Sharing System built using Java.

## Features

- Rider Management
- Driver Management
- Ride Booking
- Ride Completion
- Fare Calculation
- Driver Matching
- Ride Tracking

## Technologies Used

- Java 17
- IntelliJ IDEA
- OOP
- Strategy Pattern
- SOLID Principles

## Design Patterns Used

### Strategy Pattern

Implemented for:

#### Driver Matching

- NearestDriverStrategy
- LeastActiveDriverStrategy

#### Fare Calculation

- DefaultFareStrategy
- PeakHourFareStrategy

### Benefits

- Open for extension
- Closed for modification
- Easily configurable
- Better maintainability

## Project Structure

```text
com.airtribe.ridewise
├── model
├── strategy
├── service
├── exception
├── util
└── Main.java