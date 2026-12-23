# Assignment 2 — Vehicle Management System

**Student:** Oralbay Sanzhar  
**Group:** BDA-2601  
**Course:** Object-Oriented Programming (Java)

## Project overview

This console application models a small vehicle fleet. It demonstrates abstraction, inheritance, encapsulation, method overriding, runtime polymorphism, and the association between vehicles and drivers.

## Class hierarchy and design

`Vehicle` is an abstract superclass. Its private, final `brand` and `year` fields hold shared vehicle data. It declares abstract `startEngine()` and `stopEngine()` methods, and provides `displayInfo()` as a concrete method. `Car`, `Motorcycle`, and `Truck` directly extend `Vehicle`, call `super(brand, year, driver)` in their constructors, and override the engine methods and information display to provide type-specific behavior.

`Main` stores all three concrete objects in a `Vehicle[]` and calls their methods in a loop. The JVM selects each override at runtime, demonstrating polymorphism. Each vehicle holds a `Driver` reference. A driver is created independently and may be shared by more than one vehicle, so this relationship is aggregation as described in Lecture 3. The assignment handout calls the same relationship composition while also requiring shared drivers; those requirements conflict because composition means the part belongs to one whole. The demo assigns a driver to every vehicle, and null is handled safely if a vehicle is later unassigned.

Fields are private to protect object state. `Vehicle`'s constructor is protected so subclasses can initialize the shared state. Public methods provide the intended interface. Constructors validate required values, and `super(...)` performs constructor chaining.

## Project structure

```text
assignment2-vehicle-system/
|-- src/
|   |-- Vehicle.java
|   |-- Car.java
|   |-- Motorcycle.java
|   |-- Truck.java
|   |-- Driver.java
|   `-- Main.java
|-- docs/
|   `-- screenshots/
|       |-- uml-diagram.png
|       `-- program-output.png
|-- README.md
`-- .gitignore
```

## UML diagram

The class diagram summarizes inheritance, the optional driver association, and the classes' main fields and methods.

![UML class diagram](docs/screenshots/uml-diagram.png)

## Compile and run

From the repository root, run:

```bash
javac -d out src/*.java
java -cp out Main
```

The program output is shown in [`docs/screenshots/program-output.png`](docs/screenshots/program-output.png).

## Reflection

Inheritance let the three vehicle types reuse the shared brand, year, and driver handling in `Vehicle`, while keeping each vehicle's distinct details in its own class. The `Vehicle[]` also made it possible to process different concrete types with one loop. Overriding `startEngine()`, `stopEngine()`, and `displayInfo()` gives each subtype its own behavior while keeping the calling code simple.

I kept the fields private and exposed only the methods needed by other classes. The protected constructor allows subclasses to initialize the superclass without making its internal fields public. Since all classes are in the same package, package-private access could also be available, so choosing explicit access modifiers makes the intended boundary clearer. Driver references can be shared, and the display loop checks for a missing driver before calling its method.
