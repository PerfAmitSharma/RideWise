# Class Model

## Core Classes

### Rider

Represents a customer requesting a ride.

Attributes:

* id
* name
* location

### Driver

Represents a driver available for rides.

Attributes:

* id
* name
* currentLocation
* available

### Ride

Represents a ride booking.

Attributes:

* id
* rider
* driver
* distance
* status

### FareReceipt

Represents fare generated after ride completion.

Attributes:

* rideId
* amount
* generatedAt

---

## Service Classes

### RiderService

Responsibilities:

* Add rider
* Get rider by ID

### DriverService

Responsibilities:

* Add driver
* Get available drivers

### RideService

Responsibilities:

* Request ride
* Assign driver
* Complete ride
* Generate receipt
* Manage ride lifecycle

---

## Strategy Interfaces

### RideMatchingStrategy

Responsible for selecting a driver.

Implementations:

* NearestDriverStrategy
* LeastActiveDriverStrategy

### FareStrategy

Responsible for fare calculation.

Implementations:

* DefaultFareStrategy
* PeakHourFareStrategy

---

## Utility Classes

### IdGenerator

Generates unique identifiers for domain objects.

---

## Exception Classes

### NoDriverAvailableException

Thrown when no driver is available during ride booking.
