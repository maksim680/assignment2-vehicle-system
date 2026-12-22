import java.util.ArrayList;
import java.util.List;

public class Driver {
    private final String name;
    private final String licenseNumber;
    private final List<Vehicle> vehicles = new ArrayList<>();

    public Driver(String name, String licenseNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        else {
            this.name = name;
        }
        if(licenseNumber == null || licenseNumber.isBlank()) {
            throw new IllegalArgumentException("License number cannot be null or blank");
        }
        else {
            this.licenseNumber = licenseNumber;
        }
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        if (!vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
            vehicle.setDriver(this);
        }
    }

    public void displayDriverInfo() {
        System.out.println("Driver Info:");
        System.out.println("Name: " + name);
        System.out.println("License Number: " + licenseNumber);
    }

    public Vehicle[] getVehicleList() {
        return vehicles.toArray(new Vehicle[0]);
    }
}