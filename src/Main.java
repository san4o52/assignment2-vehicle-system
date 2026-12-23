public class Main {
    public static void main(String[] args) {
        Driver sanzhar = new Driver("Oralbay Sanzhar", "BDA-2601-DL-01");
        Driver aigerim = new Driver("Aigerim Nur", "BDA-2601-DL-02");

        Vehicle[] vehicles = {
            new Car("Toyota Camry", 2022, 4, "Petrol", sanzhar),
            new Motorcycle("Honda CB500", 2021, false, sanzhar),
            new Truck("Volvo FH", 2020, 18.0, 3, aigerim)
        };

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
