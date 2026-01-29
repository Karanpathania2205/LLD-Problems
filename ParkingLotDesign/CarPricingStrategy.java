package ParkingLotDesign;

public class CarPricingStrategy implements PricingStrategy {
    public double calculateFee(long hours) {
        return hours * 20;
    }
}

