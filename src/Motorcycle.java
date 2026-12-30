public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);

        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        startVehicleEngine("Motorcycle");
    }

    @Override
    public void stopEngine() {
        stopVehicleEngine("Motorcycle");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Has sidecar: " + hasSidecar);
    }
}
