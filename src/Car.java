/** A car with its own details. */
public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors < 1) throw new IllegalArgumentException("A car must have at least one door.");
        if (fuelType == null || fuelType.isBlank()) throw new IllegalArgumentException("Fuel type cannot be blank.");
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override public void startEngine() { engine.start(); System.out.println("Car engine started with the ignition key."); }
    @Override public void stopEngine() { engine.stop(); System.out.println("Car engine stopped."); }
    @Override public void displayInfo() {
        super.displayInfo();
        System.out.printf("Car: %d doors, %s%n", doors, fuelType);
    }
}

