public class Motorcycle extends Vehicle {
    final private boolean hasSidecar;
    Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started");
    }
    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stopped");
    }
    @Override
    void displayInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
        System.out.println("has sidecar?: " + hasSidecar);
    }
}
