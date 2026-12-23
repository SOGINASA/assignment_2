package assignment_2.src;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2021, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Ural", 2019, true);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);

        Driver dias = new Driver("Dias Nurlanov", "KZ-104582");
        Driver madina = new Driver("Madina Akhmetova", "KZ-207319");

        car.setDriver(dias);
        truck.setDriver(dias);
        motorcycle.setDriver(madina);

        Vehicle[] vehicles = {car, motorcycle, truck};

        System.out.println("=== Vehicles ===");
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] != null) {
                vehicles[i].startEngine();
                vehicles[i].displayInfo();
                vehicles[i].stopEngine();
                System.out.println();
            }
        }

        System.out.println("=== Drivers ===");
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] != null) {
                System.out.print(vehicles[i].brand + " - ");
                vehicles[i].displayDriver();
            }
        }
    }
}
