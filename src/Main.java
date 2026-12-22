void main(){
    Car car = new Car("BMW", 2025, 4, "Diesel");
    Motorcycle motorcycle = new Motorcycle("A", 2022, false);
    Truck truck = new Truck("B", 2020, 32, 9);
    Driver driver = new Driver("Arthur", "240NBA");
    driver.addVehicle(car);
    driver.addVehicle(motorcycle);
    driver.addVehicle(truck);
    Vehicle[] vehicleList = driver.getVehicleList();
    for(Vehicle v : vehicleList) {
        v.startEngine();
        v.displayInfo();
        v.stopEngine();
        v.displayDriverInfo();
    }
}