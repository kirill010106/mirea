package app;

import vehicles.Car;
import vehicles.ElectricCar;
import vehicles.Vehicle;

public class Main {
    public static void main(String[] args) {

        Vehicle car = new Car("Mercedes", "123123", "black", 2024, "Max", 816, "Fuel");
        Vehicle electricCar = new ElectricCar("Tesla", "777777", "white", 2025, "Leo", 777, "Electric", 120000);
        System.out.println(car);
        System.out.println(car.vehicleType());
        System.out.println(electricCar);
        System.out.println(electricCar.vehicleType());
        System.out.println("---");
        car.setColor("yellow");
        car.setLicense("282828");
        System.out.println(car);
        electricCar.setModel("BMW");
        electricCar.setOwnerName("Vadim");
        System.out.println(electricCar);

    }
}