public class Truck extends Vehicle {
    final private double capacity;
    final private int numAxles;
    Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if(capacity < 0){
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        else{
            this.capacity = capacity;
        }
        if(numAxles < 0){
            throw new IllegalArgumentException("Number of axles cannot be negative");
        }
        else{
            this.numAxles = numAxles;
        }
    }
    @Override
    public void startEngine() {
        System.out.println("Truck engine started");
    }
    @Override
    public void stopEngine() {
        System.out.println("Truck engine stopped");
    }
    @Override
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
        System.out.println("Capacity: " + capacity);
        System.out.println("Number of Axles: " + numAxles);
    }
}
