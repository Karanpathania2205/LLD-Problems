package RideBookingService;

class XLFareStrategy implements FareCalculationStrategy {
    public double calculateFare(Ride ride) {
        return 200.0;
    }
}
