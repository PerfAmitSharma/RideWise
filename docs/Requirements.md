# RideWise - Requirements Document

## Project Overview

RideWise is a console-based Ride Sharing System inspired by applications such as Uber and Ola.

The application allows riders to request rides, drivers to accept rides, fare calculation based on configurable strategies, and ride lifecycle management.

The objective of this project is to demonstrate Low Level Design (LLD) principles, Object-Oriented Programming concepts, SOLID principles, and Strategy Pattern implementation.

---

## Functional Requirements

### Rider Management

* Add a new rider
* View rider details
* Retrieve rider information using Rider ID

### Driver Management

* Add a new driver
* Mark driver as available or unavailable
* View available drivers

### Ride Booking

* Rider can request a ride
* System assigns an available driver
* Ride status changes from REQUESTED to ASSIGNED

### Ride Completion

* Complete an active ride
* Calculate fare using Fare Strategy
* Generate fare receipt
* Mark driver as available again

### Ride Tracking

* View all rides
* Search ride by Ride ID
* Track ride status

---

## Non Functional Requirements

* Low Coupling
* High Cohesion
* Extensible Design
* Strategy Pattern Support
* Maintainable Code
* Readable Code Structure

---

## Assumptions

* Data is stored in-memory.
* No database is used.
* One driver can handle one ride at a time.
* Driver availability is managed manually by the system.
* Console-based interaction only.

---

## Technologies Used

* Java 17
* IntelliJ IDEA
* Object-Oriented Programming
* Strategy Pattern
* Exception Handling
