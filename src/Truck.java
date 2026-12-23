public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles, Driver driver) {
        super(brand, year, driver);
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive.");
        if (numAxles < 2) throw new IllegalArgumentException("A truck must have at least two axles.");
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override public void startEngine() { System.out.println("Truck diesel engine started."); }
    @Override public void stopEngine() { System.out.println("Truck engine stopped."); }
    @Override public void displayInfo() {
        System.out.printf("Truck: %s (%d), %.1f-ton capacity, %d axles%n", getBrand(), getYear(), capacity, numAxles);
    }
}
