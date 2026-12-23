package assignment_2.src;

public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: engine started with a button");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", fuel type: " + fuelType);
    }
}
