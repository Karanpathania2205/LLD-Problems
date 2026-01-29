package ParkingLotDesign;

public class PricingStrategyFactory {

    public static PricingStrategy getStrategy(VehicleType type) {
        switch (type) {
            case CAR:
                return new CarPricingStrategy();
            case BIKE:
                return new BikePricingStrategy();
            case HANDICAPPED:
                return new HandicappedPricingStrategy();
            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}

