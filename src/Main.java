public class Main {
    public static void main(String[] args) {
        Driver alex = new Driver("Alex", "DL101");
        Driver sam = new Driver("Sam", "DL102");

        Vehicle car = new Car("Toyota", 2022, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Honda", 2021, false);
        Vehicle truck = new Truck("Volvo", 2020, 12.5, 3);

        car.setDriver(alex);
        motorcycle.setDriver(alex);
        truck.setDriver(sam);

        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            Driver driver = vehicle.getDriver();
            if (driver != null) {
                driver.displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
