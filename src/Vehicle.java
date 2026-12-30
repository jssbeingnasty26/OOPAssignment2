public abstract class Vehicle {

    protected String brand;
    protected int year;

    private Driver driver;
    private final Engine engine;

    public Vehicle(String brand, int year) {
        this.brand = brand == null ? "Unknown" : brand;
        this.year = year;
        this.driver = null;
        this.engine = new Engine();
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    protected void startVehicleEngine(String vehicleType) {
        engine.start(vehicleType);
    }

    protected void stopVehicleEngine(String vehicleType) {
        engine.stop(vehicleType);
    }

    void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }
}
