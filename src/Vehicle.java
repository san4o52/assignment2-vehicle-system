/** Common abstraction shared by every vehicle in the fleet. */
public abstract class Vehicle {
    private final String brand;
    private final int year;
    protected final Engine engine = new Engine();
    // Aggregation: the driver exists independently of the vehicle.
    private Driver driver;

    protected Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) throw new IllegalArgumentException("Brand cannot be blank.");
        if (year < 1886) throw new IllegalArgumentException("Year must be 1886 or later.");
        this.brand = brand;
        this.year = year;
    }

    public final String getBrand() { return brand; }
    public final int getYear() { return year; }
    public final Driver getDriver() { return driver; }

    /** Assigns a driver; null is allowed to represent an unassigned vehicle. */
    public final void setDriver(Driver driver) { this.driver = driver; }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.printf("%s (%d)%n", brand, year);
    }
}

