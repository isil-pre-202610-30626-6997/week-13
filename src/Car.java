public class Car extends Vehicle {
    private double insuranceRate;

    public Car(String plateNumber, String brand, double dailyRate, double insuranceRate) {
        super(plateNumber, brand, dailyRate);
        this.insuranceRate = insuranceRate;
    }

    public double getInsuranceRate() {
        return insuranceRate;
    }

    public void setInsuranceRate(double insuranceRate) {
        this.insuranceRate = insuranceRate;
    }

    @Override
    public double calculateRentalCost(int days) {
        return (getDailyRate() + insuranceRate) * days;
    }

    

}
