package assignment_2.src;

public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: diesel engine is warming up and started");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: engine stopped, parking brake is on");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, axles: " + numAxles);
    }
}
