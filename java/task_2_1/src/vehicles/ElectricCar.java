package vehicles;

public class ElectricCar extends Car {
    private int batteryCapacity;

    public ElectricCar(String model, String license, String color, int year, String ownerName, int insuranceNumber, String engineType, int batteryCapacity) {
        super(model, license, color, year, ownerName, insuranceNumber, engineType);
        this.batteryCapacity = batteryCapacity;
    }

    public ElectricCar() {
        super();
        this.engineType = "Electric";
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public String vehicleType() {
        return "Electric Car";
    }

    @Override
    public String toString() {
        return super.toString() + "; ElectricCarProperties{" +
                "batteryCapacity=" + batteryCapacity + '}';
    }
}
