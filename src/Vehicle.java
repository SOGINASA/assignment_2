package assignment_2.src;

public abstract class Vehicle {
    protected String brand;
    protected int year;

    private Driver driver;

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

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        if (driver == null) {
            System.out.println("Cannot assign an empty driver");
        } else {
            this.driver = driver;
        }
    }

    void displayDriver() {
        if (driver == null) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
