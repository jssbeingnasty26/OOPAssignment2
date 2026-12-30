public class Engine {

    private boolean running;

    public Engine() {
        running = false;
    }

    public void start(String vehicleType) {
        if (!running) {
            running = true;
            System.out.println(vehicleType + " engine started.");
        } else {
            System.out.println(vehicleType + " engine is already running.");
        }
    }

    public void stop(String vehicleType) {
        if (running) {
            running = false;
            System.out.println(vehicleType + " engine stopped.");
        } else {
            System.out.println(vehicleType + " engine is already stopped.");
        }
    }
}