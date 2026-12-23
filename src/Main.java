/** Runs the vehicle examples. */
public class Main {
    public static void main(String[] args) {
        Driver sanzhar = new Driver("Oralbay Sanzhar", "BDA-2601-DL-01");
        Driver aigerim = new Driver("Aigerim Nur", "BDA-2601-DL-02");

        Vehicle[] vehicles = {
            new Car("Toyota Camry", 2022, 4, "Petrol"),
            new Motorcycle("Honda CB500", 2021, false),
            new Truck("Volvo FH", 2020, 18.0, 3)
        };

        vehicles[0].setDriver(sanzhar);
        vehicles[1].setDriver(sanzhar);
        vehicles[2].setDriver(aigerim);

        System.out.println("=== Vehicle Management System ===");
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.print("Assigned ");
            Driver driver = vehicle.getDriver();
            if (driver != null) driver.displayDriverInfo();
            else System.out.println("driver: none");
            System.out.println();
        }
    }
}

