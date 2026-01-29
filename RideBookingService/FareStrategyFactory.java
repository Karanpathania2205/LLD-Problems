package RideBookingService;

class FareStrategyFactory {
    public static FareCalculationStrategy getStrategy(CarType type) {
        return switch (type) {
            case MINI -> new MiniFareStrategy();
            case XL -> new XLFareStrategy();
        };
    }
}
