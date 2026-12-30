public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);

        this.doors = doors;
        this.fuelType = fuelType == null ? "Unknown" : fuelType;
    }

    @Override
    public void startEngine() {
        startVehicleEngine("Car");
    }

    @Override
    public void stopEngine() {
        stopVehicleEngine("Car");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Doors: " + doors);
        System.out.println("Fuel type: " + fuelType);
    }
}