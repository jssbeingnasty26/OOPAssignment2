public class Main {

    public static void main(String[] args) {

        Car car = new Car("Toyota", 2022, 4, "Petrol");

        Motorcycle motorcycle =
                new Motorcycle("Yamaha", 2021, false);

        Truck truck = new Truck("Volvo", 2020, 18.5, 6);


        Driver driverOne =
                new Driver("Alex Morgan", "DL-10025");

        Driver driverTwo =
                new Driver("Jamie Lee", "DL-20418");


        car.setDriver(driverOne);
        truck.setDriver(driverOne);
        motorcycle.setDriver(driverTwo);


        Vehicle[] vehicles = {car, motorcycle, truck};


        for (Vehicle vehicle : vehicles) {

            System.out.println("==============================");

            vehicle.startEngine();

            vehicle.displayInfo();

            vehicle.stopEngine();


            System.out.println("Driver information:");

            Driver assignedDriver = vehicle.getDriver();

            if (assignedDriver != null) {
                assignedDriver.displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
        }

        System.out.println("==============================");
    }
}