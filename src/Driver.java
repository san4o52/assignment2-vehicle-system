/** Independent driver objects may be shared by multiple vehicles (aggregation). */
public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Driver name cannot be blank.");
        if (licenseNumber == null || licenseNumber.isBlank()) throw new IllegalArgumentException("License number cannot be blank.");
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.printf("Driver: %s | License: %s%n", name, licenseNumber);
    }
}

