package RideBookingService;

class MiniFareStrategy implements FareCalculationStrategy {
    public double calculateFare(Ride ride) {
        return 100.0;
    }
}
