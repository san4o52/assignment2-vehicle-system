# Assignment 2 — Vehicle Management System

**Student:** Oralbay Sanzhar  
**Group:** BDA-2601  
**Course:** Object-Oriented Programming (Java)

## Project overview

This console application models a small vehicle fleet. It demonstrates abstraction, inheritance, encapsulation, method overriding, runtime polymorphism, and the association between vehicles and drivers.

## Class hierarchy and design

`Vehicle` is an abstract superclass. Its private, final `brand` and `year` fields hold shared vehicle data. It declares abstract `startEngine()` and `stopEngine()` methods, and provides `displayInfo()` as a concrete method. `Car`, `Motorcycle`, and `Truck` directly extend `Vehicle`, call `super(brand, year, driver)` in their constructors, and override the engine methods and information display to provide type-specific behavior.

`Main` stores all three concrete objects in a `Vehicle[]` and calls their methods in a loop. The JVM selects each override at runtime, demonstrating polymorphism. Each vehicle holds a `Driver` reference. A driver is an independent object that may be shared by more than one vehicle, demonstrating aggregation. The vehicle's reference is initialized in its constructor and can later be changed with `setDriver`; null is handled safely when displaying driver details.

Fields are private to protect object state. `Vehicle`'s constructor is protected so subclasses can initialize the shared state. Public methods provide the intended interface. Constructors validate required values, and `super(...)` performs constructor chaining.

## Project structure

```text
Assignment2/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       ├── program-output.png
│       ├── idea-with-output.png
│       └── program-output.txt
├── .gitignore
└── README.md
```

## Compile and run

From the `Assignment2` directory, run:

```bash
javac -d out src/*.java
java -cp out Main
```

The close-up PowerShell output screenshot is [`docs/screenshots/program-output.png`](docs/screenshots/program-output.png), with the full IDEA context at [`docs/screenshots/idea-with-output.png`](docs/screenshots/idea-with-output.png). To compile and run the project and recreate both screenshots, open the project in IntelliJ IDEA, show its Windows PowerShell terminal, and run `powershell -ExecutionPolicy Bypass -File .\run-and-capture.ps1`. The captured text output is also available at [`docs/screenshots/program-output.txt`](docs/screenshots/program-output.txt).

## Reflection

Inheritance let the three vehicle types reuse the shared brand, year, and driver handling in `Vehicle`, while keeping each vehicle's distinct details in its own class. The `Vehicle[]` also made it possible to process different concrete types with one loop. Overriding `startEngine()`, `stopEngine()`, and `displayInfo()` gives each subtype its own behavior while keeping the calling code simple.

I kept the fields private and exposed only the methods needed by other classes. The protected constructor allows subclasses to initialize the superclass without making its internal fields public. Since all classes are in the same package, package-private access could also be available, so choosing explicit access modifiers makes the intended boundary clearer. Driver references can be shared, and the display loop checks for a missing driver before calling its method.
