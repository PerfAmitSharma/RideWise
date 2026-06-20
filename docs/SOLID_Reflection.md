# SOLID Principles Reflection

## Single Responsibility Principle (SRP)

Each class has one responsibility.

Examples:

* RiderService manages riders.
* DriverService manages drivers.
* RideService manages rides.
* FareStrategy calculates fares.

---

## Open Closed Principle (OCP)

The system is open for extension and closed for modification.

Examples:

New fare calculation strategies can be added without modifying RideService.

Example:

* DefaultFareStrategy
* PeakHourFareStrategy

---

## Liskov Substitution Principle (LSP)

Any FareStrategy implementation can replace another implementation without affecting system behavior.

Examples:

* DefaultFareStrategy
* PeakHourFareStrategy

Both can be used interchangeably.

---

## Interface Segregation Principle (ISP)

Small focused interfaces are used.

Examples:

* FareStrategy
* RideMatchingStrategy

Clients only depend on methods they actually use.

---

## Dependency Inversion Principle (DIP)

High-level modules depend on abstractions rather than concrete implementations.

RideService depends on:

* FareStrategy
* RideMatchingStrategy

instead of concrete classes.

This makes the application flexible and testable.

---

## Benefits Achieved

* Better maintainability
* Extensibility
* Testability
* Cleaner architecture
* Reusable business logic
