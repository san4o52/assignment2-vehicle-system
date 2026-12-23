/** A motorcycle with its own details. */
public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override public void startEngine() { engine.start(); System.out.println("Motorcycle engine started with the starter button."); }
    @Override public void stopEngine() { engine.stop(); System.out.println("Motorcycle engine stopped."); }
    @Override public void displayInfo() {
        super.displayInfo();
        System.out.printf("Motorcycle: sidecar %s%n", hasSidecar ? "yes" : "no");
    }
}

