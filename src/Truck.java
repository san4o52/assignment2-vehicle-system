/** A truck with its own details. */
public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive.");
        if (numAxles < 2) throw new IllegalArgumentException("A truck must have at least two axles.");
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override public void startEngine() { engine.start(); System.out.println("Truck diesel engine started."); }
    @Override public void stopEngine() { engine.stop(); System.out.println("Truck engine stopped."); }
    @Override public void displayInfo() {
        super.displayInfo();
        System.out.printf(java.util.Locale.US, "Truck: %.1f-ton capacity, %d axles%n", capacity, numAxles);
    }
}

