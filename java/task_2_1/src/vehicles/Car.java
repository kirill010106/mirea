package vehicles;

public class Car extends Vehicle{
    private String ownerName;
    private int insuranceNumber;

    public Car(String model, String license, String color, int year, String ownerName, int insuranceNumber, String engineType) {
        super(model, license, color, year, ownerName, insuranceNumber, engineType);
    }

    public Car() {
        super();
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setInsuranceNumber(int insuranceNumber) {
        this.insuranceNumber = insuranceNumber;
    }

    public int getInsuranceNumber() {
        return insuranceNumber;
    }

    @Override
    public String vehicleType() {
        return "Car";
    }

}
