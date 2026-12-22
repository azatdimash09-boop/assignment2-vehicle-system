# Vehicle Management System

A Java console application demonstrating abstraction, inheritance, overriding and driver associations.

## Project Overview

Vehicle is an abstract superclass containing the brand and year. Car, Motorcycle and Truck implement engine operations and display their own details. Each vehicle holds a reference to a Driver. The same driver can be assigned to several vehicles.

The assignment calls the vehicle-to-driver relationship composition and the shared-driver relationship aggregation. Since the same Driver can exist independently and be shared, the implemented relationship has aggregation semantics. Vehicle owns its reference to the driver.

## Class Hierarchy

- **Vehicle** provides the constructor, concrete displayInfo() method and abstract startEngine() and stopEngine() methods.
- **Car** adds doors and fuelType.
- **Motorcycle** adds hasSidecar.
- **Truck** adds capacity and numAxles.
- **Driver** stores a name and license number.
- **Main** creates a Vehicle array and processes it in a loop.

Each subclass uses super(brand, year) and overrides the engine methods. Its displayInfo() calls the superclass implementation before printing its own fields.

The shared brand and year fields are protected, so they are accessible to subclasses and classes in the same package. Driver and subclass fields are private. Package-private access is available within the same package, but is not used for fields in this design.

![Class diagram](docs/uml-diagram.png)

## Compile and Run

Install JDK 17 or later. From the project root:

```sh
javac -d out src/*.java
java -cp out Main
```

## Screenshots

The following screenshot shows Main.java and the program output in the terminal.

![Program output](docs/screenshots/program-output.png)

## Reflection

Inheritance keeps common data and behavior in one place. The superclass constructor initializes the shared fields, and the subclasses add only their own data. This makes the class hierarchy easier to maintain.

Overriding gives each vehicle its own engine behavior. Choosing access levels requires care because protected members are also visible within the package. Private fields help keep implementation details contained, while package-private access can be useful for collaborating classes in the same package.

## Testing

```sh
javac -d out src/*.java tests/VehicleSystemTest.java
java -cp out VehicleSystemTest
```

The checks verify constructor data, overridden methods, subclass details, shared drivers and an unassigned driver. Main also checks for a null driver before displaying it.
