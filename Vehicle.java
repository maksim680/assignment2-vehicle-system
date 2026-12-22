public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;
    public void setDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null");
        }
        else {
            this.driver = driver;
        }
    }
    Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be null or blank");
        } else {
            this.brand = brand;
        }
        if (year < 0) {
            throw new IllegalArgumentException("Year cannot be negative");
        } else {
            this.year = year;
        }
    }
    abstract void startEngine();
    abstract void stopEngine();
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
    void displayDriverInfo() {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null");
        }
        else {
            this.driver.displayDriverInfo();
        }
    }
}
