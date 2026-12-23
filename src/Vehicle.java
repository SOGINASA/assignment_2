package assignment_2.src;

public abstract class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.isEmpty()) {
            System.out.println("Invalid brand, using Unknown");
            brand = "Unknown";
        }
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }
}
