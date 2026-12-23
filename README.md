# Assignment 2: Vehicle Management System

Java program for the OOP course at AITU. It shows inheritance, abstraction and the connection between vehicles and their drivers.

## Project Overview

The program stores different vehicles (car, motorcycle, truck) in one array, starts and stops their engines, and prints information about them and their drivers.

- **Abstraction:** `Vehicle` is an abstract class. It says that every vehicle can start and stop its engine, but does not say how.
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle` and get `brand`, `year` and the driver from it.
- **Composition ("has a"):** every `Vehicle` has a `Driver` field.
- **Aggregation:** one `Driver` can be used by several vehicles. In `Main`, the same driver is assigned to the car and the truck.

The driver is created outside the vehicle and can exist without it, so strictly speaking this relationship is aggregation. The assignment calls the `Driver` field composition because a vehicle contains a driver.

## Class Hierarchy

```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Vehicle has a Driver
```

- `Vehicle` is the abstract superclass. It stores what every vehicle has: `brand`, `year` and `driver`.
- `Car` adds the number of `doors` and the `fuelType`.
- `Motorcycle` adds `hasSidecar`, which shows if it has a sidecar.
- `Truck` adds `capacity` in tons and the number of axles, `numAxles`.
- `Driver` is not a vehicle, so it is not a subclass. It stores the driver's `name` and `licenseNumber`.

All three subclasses inherit directly from `Vehicle`, and indirectly from `Object`. Their constructors call `super(brand, year)`, so the common fields are set in one place.

### Overridden methods

- `startEngine()` and `stopEngine()` are abstract in `Vehicle`, so each subclass has its own version with a different message.
- `displayInfo()` prints the brand and year in `Vehicle`. Subclasses call `super.displayInfo()` and then print their own fields.

### Access modifiers

- `private` is used for the fields of the subclasses and `Driver`, and for `driver` in `Vehicle`. Only the class itself can change them.
- `protected` is used for `brand` and `year`, because the subclasses need them in their messages. In Java, classes from the same package can also see them.
- Default (no modifier) is used for `displayDriver()`, because it is needed only inside this package.
- `public` is used for the classes, constructors and main methods, so they are available everywhere.

### Null handling

- `setDriver(null)` prints a message and keeps the old driver.
- `displayDriver()` prints `No driver assigned` if there is no driver.
- An empty or `null` brand is replaced with `Unknown`.
- The loops in `Main` skip empty places in the array.

## How to Compile and Run

The classes are in the package `assignment_2.src`, so run these commands from the project folder (the one with this README):

```
javac -d out src/*.java
java -cp out assignment_2.src.Main
```

Or run `Main` in IntelliJ IDEA.

## Screenshots

![Program output](docs/screenshots/output.png)

The same output as text:

```
=== Vehicles ===
Toyota car: engine started with a button
Brand: Toyota, year: 2021
Doors: 4, fuel type: petrol
Toyota car: engine stopped

Ural motorcycle: engine started with a kick
Brand: Ural, year: 2019
Has sidecar: true
Ural motorcycle: engine stopped, stand is down

Volvo truck: diesel engine is warming up and started
Brand: Volvo, year: 2018
Capacity: 18.5 t, axles: 3
Volvo truck: engine stopped, parking brake is on

=== Drivers ===
Toyota - Driver: Dias Nurlanov, license: KZ-104582
Ural - Driver: Madina Akhmetova, license: KZ-207319
Volvo - Driver: Dias Nurlanov, license: KZ-104582
```

## Reflection

Inheritance made the design simpler because the common code is written only once. `brand`, `year`, the driver and the check for an empty driver are in `Vehicle`, so `Car`, `Motorcycle` and `Truck` contain only what is different about them. Method overriding made each vehicle behave in its own way: the loop in `Main` calls the same `startEngine()` for every element of the array, but the car, the motorcycle and the truck print different messages. In `displayInfo()` the subclasses call `super.displayInfo()` first, so they add their own fields without copying the code that prints the brand and year.

The less obvious part was access modifiers. In Java, `protected` gives access not only to subclasses but also to all classes in the same package, so `Main` can read `brand` directly even though it is not a vehicle. This means `protected` protects the fields less than it seems when all classes are in one package. Default access has the opposite limit: `displayDriver()` works here only because `Main` is in the same package as `Vehicle`, and if it was moved to another package, the method would have to become `public`. For this reason I kept the `driver` field `private`, so it can only be changed through `setDriver()`, which checks for `null`.
