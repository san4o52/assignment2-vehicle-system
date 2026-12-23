public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar, Driver driver) {
        super(brand, year, driver);
        this.hasSidecar = hasSidecar;
    }

    @Override public void startEngine() { System.out.println("Motorcycle engine started with the starter button."); }
    @Override public void stopEngine() { System.out.println("Motorcycle engine stopped."); }
    @Override public void displayInfo() {
        System.out.printf("Motorcycle: %s (%d), sidecar: %s%n", getBrand(), getYear(), hasSidecar ? "yes" : "no");
    }
}
