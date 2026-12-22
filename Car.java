public class Car extends Vehicle{
    final private int doors;
    final private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if(doors < 0){
            throw new IllegalArgumentException("Invalid number of doors");
        }
        else{
            this.doors = doors;
        }
        if(fuelType == null || fuelType.isBlank()){
            throw new IllegalArgumentException("Fuel type cannot be null or blank");
        }
        else{
            this.fuelType = fuelType;
        }
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started");
    }
    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped");
    }
    @Override
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
        System.out.println("Number of doors: " + doors);
        System.out.println("Fuel type: " + fuelType);
    }
}
