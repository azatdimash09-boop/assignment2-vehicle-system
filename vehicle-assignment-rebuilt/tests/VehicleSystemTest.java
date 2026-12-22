import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleSystemTest {
    private static void checkOutput(Vehicle vehicle, String... expected) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream capture = new PrintStream(buffer)) {
            System.setOut(capture);
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        } finally {
            System.setOut(original);
        }
        String output = buffer.toString();
        for (String text : expected) {
            if (!output.contains(text)) {
                throw new AssertionError("Missing: " + text + "\n" + output);
            }
        }
    }

    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 2022, 4, "Petrol");
        Vehicle bike = new Motorcycle("Honda", 2021, false);
        Vehicle truck = new Truck("Volvo", 2020, 12.5, 3);

        checkOutput(car, "Car engine started.", "Car engine stopped.",
                "Brand: Toyota, Year: 2022", "Doors: 4, Fuel: Petrol");
        checkOutput(bike, "Motorcycle engine started.", "Motorcycle engine stopped.",
                "Brand: Honda, Year: 2021", "Has sidecar: false");
        checkOutput(truck, "Truck engine started.", "Truck engine stopped.",
                "Brand: Volvo, Year: 2020", "Capacity: 12.5, Axles: 3");

        Driver driver = new Driver("Alex", "DL101");
        car.setDriver(driver);
        bike.setDriver(driver);
        if (car.getDriver() != driver || bike.getDriver() != driver
                || truck.getDriver() != null) {
            throw new AssertionError("Driver association failed");
        }
        Vehicle[] vehicles = {car, bike, truck};
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                throw new AssertionError("Missing vehicle");
            }
        }
        System.out.println("All tests passed.");
    }
}
