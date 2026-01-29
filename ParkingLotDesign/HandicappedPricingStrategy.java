package ParkingLotDesign;

public class HandicappedPricingStrategy implements PricingStrategy {
    public double calculateFee(long hours) {
        return hours * 5;
    }
}

