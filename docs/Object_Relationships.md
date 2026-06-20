# Object Relationships

## Rider -> Ride (Association)

A Rider can request multiple rides.

Relationship Type:
Association

Example:

Rider -----> Ride

---

## Driver -> Ride (Association)

A Driver can be assigned to multiple rides over time.

Relationship Type:
Association

Example:

Driver -----> Ride

---

## Ride -> FareReceipt (Composition)

FareReceipt is created only after ride completion and belongs to a specific ride.

Relationship Type:
Composition

Example:

Ride ♦-----> FareReceipt

---

## RideService -> Strategy Objects (Composition)

RideService uses strategy objects to perform ride allocation and fare calculation.

Relationship Type:
Composition

Example:

RideService ♦-----> RideMatchingStrategy

RideService ♦-----> FareStrategy

---

## Benefits of Relationships

- Low Coupling
- High Cohesion
- Better Extensibility
- Easy Maintenance
- Supports SOLID Principles