# Assignment 2 вЂ” Vehicle Management System

**Student:** Oralbay Sanzhar  
**Group:** BDA-2601  
**Course:** Object-Oriented Programming (Java)

## Project overview

This console application models a small vehicle fleet. It demonstrates abstraction, inheritance, encapsulation, method overriding, runtime polymorphism, composition through an owned `Engine`, and aggregation through independently created `Driver` objects.

## Class hierarchy and design

`Vehicle` is an abstract superclass. Its private, final `brand` and `year` fields hold shared vehicle data, and it owns a private, final `Engine` created with each vehicle. This is composition: the engine is part of the vehicle and is not shared. `Car`, `Motorcycle`, and `Truck` directly extend `Vehicle`, call `super(brand, year)` in their constructors, and override the engine methods and information display. Each override calls `super.displayInfo()` before printing its vehicle-specific details.

`Main` stores all three concrete objects in a `Vehicle[]` and calls their methods in a loop. The JVM selects each override at runtime, demonstrating polymorphism. Each vehicle can hold a `Driver` reference assigned through `setDriver()`. Drivers are created independently and may be shared by vehicles, so this is aggregation. The assignment text describes the driver as both composition and aggregation. Here, Engine is composition because each vehicle creates and owns its engine. Driver is aggregation because it is created outside the vehicle and can be shared. The demo assigns a driver to each vehicle, so no vehicle is unassigned during this run.

Fields are private to protect object state. `Vehicle`'s constructor is protected so subclasses can initialize the shared state. Public methods provide the intended interface. Constructors validate required values, and `super(...)` performs constructor chaining.

## Project structure

```text
assignment2-vehicle-system/
|-- src/
|   |-- Vehicle.java
|   |-- Engine.java
|   |-- Car.java
|   |-- Motorcycle.java
|   |-- Truck.java
|   |-- Driver.java
|   `-- Main.java
|-- docs/
|   |-- uml-diagram.png
|   `-- screenshots/
|       `-- program-output.png
|-- README.md
`-- .gitignore
```

## UML diagram

The diagram shows inheritance, composition (`Vehicle` owns one `Engine`), and aggregation (`Driver` objects may be shared by vehicles).

![UML class diagram](docs/uml-diagram.png)

## Compile and run

From the repository root, run:

```bash
javac -d out src/*.java
java -cp out Main
```

The program output is shown in [`docs/screenshots/program-output.png`](docs/screenshots/program-output.png).

## Reflection

Inheritance let the three vehicle types reuse the shared brand, year, and driver handling in `Vehicle`, while keeping each vehicle's distinct details in its own class. The `Vehicle[]` also made it possible to process different concrete types with one loop. Overriding `startEngine()`, `stopEngine()`, and `displayInfo()` gives each subtype its own behavior while keeping the calling code simple.

I kept the fields private and exposed only the methods needed by other classes. The `Vehicle` constructor is protected, so subclasses can call it even if they are declared in another package; a default-access (package-private) constructor is available only to classes in the same package. Because these classes are in the default package, package-private access would work here, but protected makes the inheritance boundary explicit. Driver references can be shared, and the display loop checks for a missing driver before calling its method.

