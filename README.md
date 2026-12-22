# Assignment 2: Vehicle Management System

## Project Overview

This project is a Java Vehicle Management System that demonstrates object-oriented programming with inheritance, abstraction, composition, and aggregation. The `Vehicle` abstract class provides shared state and behavior for cars, motorcycles, and trucks. Each concrete vehicle has its own additional fields and implementation of engine operations.

The design uses inheritance to share the brand and year fields, constructor behavior, and common information display through `Vehicle`. Each subclass overrides `startEngine()`, `stopEngine()`, and `displayInfo()` where additional information is needed. A `Driver` object is associated with one or more `Vehicle` objects: each vehicle stores its assigned driver, while the driver maintains a list of assigned vehicles. The `Main` class processes all vehicles through a polymorphic `Vehicle[]` array.

## Class Hierarchy

```text
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver ── Vehicle (composition and aggregation)
```

- **Vehicle** is the abstract superclass. It contains protected `brand` and `year` fields and a private `Driver` reference. It declares abstract `startEngine()` and `stopEngine()` methods and provides concrete `displayInfo()` and `displayDriverInfo()` methods.
- **Car** extends `Vehicle` and adds private `doors` and `fuelType` fields. Its constructor validates the values and calls `super(brand, year)`.
- **Motorcycle** extends `Vehicle` and adds a private `hasSidecar` field. Its constructor calls `super(brand, year)`.
- **Truck** extends `Vehicle` and adds private `capacity` and `numAxles` fields. Its constructor validates the values and calls `super(brand, year)`.
- **Driver** contains private `name` and `licenseNumber` fields and a list of associated vehicles. `addVehicle()` validates and links a vehicle while preventing duplicate entries.

The subclasses override the abstract engine methods and can also override `displayInfo()` to include subclass-specific details. Protected fields allow direct access from subclasses, private fields provide encapsulation, and package-private constructors/methods keep the example classes within the project package. `setDriver()` and `displayDriverInfo()` safely reject an unassigned or null driver before use.

## How Composition and Aggregation Work

- **Composition:** A `Vehicle` has an associated `Driver`, represented by the private `Driver` field. Assigning a driver makes the relationship part of the vehicle's state.
- **Aggregation:** One `Driver` may be associated with multiple `Vehicle` objects. The driver's `List<Vehicle>` maintains that collection, and `getVehicleList()` returns the associated vehicles as an array for processing in `Main`.

## Repository Structure

```text
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

## Compile and Run

From the project root:

```bash
javac src/*.java
java -cp src Main
```

Alternatively, run from the source directory:

```bash
cd src
javac *.java
java Main
```

## Program Output

The program creates a car, motorcycle, and truck, assigns one driver to all three, stores the vehicles in a `Vehicle[]`, and processes them polymorphically. The following screenshot demonstrates the engine messages, vehicle details, and driver information:

![Vehicle Management System output](docs/screenshots/Screenshot_2026-12-22_at_16.53.39.png)

## Testing

The implementation was checked for:

- Independent construction and behavior of `Car`, `Motorcycle`, and `Truck`
- Correct use of `super(brand, year)` constructor chaining
- Correctly overridden `startEngine()`, `stopEngine()`, and `displayInfo()` methods
- Successful assignment and display of a driver for every vehicle
- Safe handling of null and invalid constructor or association values
- Processing of mixed vehicle types through a `Vehicle[]` array without type errors

## Reflection

Inheritance simplified the design by centralizing shared fields and behavior in `Vehicle`, reducing duplicated code for brand and year handling and enabling polymorphic processing in `Main`. Method overriding allowed each subclass to provide its own engine messages and to display additional subclass-specific details, while the loop still called the same methods on every vehicle.

Protected fields made it possible for subclasses to access inherited brand and year values directly, while private fields kept the specialized vehicle and driver data encapsulated. The main challenge with access modifiers was choosing between direct subclass access and stronger encapsulation: protected was appropriate for inheritance, but private was preferable for fields that only the declaring class should modify. Constructor validation and null checks also helped prevent invalid objects and association failures.
