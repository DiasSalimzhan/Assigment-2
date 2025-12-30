public class Main {
    public static void main(String[] args) {

        Driver driver1 = new Driver("Ali", "KZ12345");
        Driver driver2 = new Driver("Dias", "KZ67890");

        Vehicle car = new Car("Toyota", 2020, 4, "Petrol");
        Vehicle bike = new Motorcycle("Yamaha", 2019, false);
        Vehicle truck = new Truck("Volvo", 2018, 10.5, 4);

        car.setDriver(driver1);
        bike.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, bike, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.driver.displayDriverInfo();
            v.stopEngine();
            System.out.println("----");
        }
    }
}
