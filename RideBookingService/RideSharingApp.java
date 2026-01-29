package RideBookingService;

public class RideSharingApp {
    public static void main(String[] args) {

        DriverService driverService = new DriverService();
        NotificationService notificationService = new NotificationService();
        RideService rideService = new RideService(driverService, notificationService);

        Driver d1 = new Driver("D1", "Amit", CarType.MINI);
        Driver d2 = new Driver("D2", "Rahul", CarType.MINI);

        driverService.addDriver(d1);
        driverService.addDriver(d2);

        User user = new User("U1", "Karan");

        Ride ride = rideService.requestRide(
                user,
                "Indiranagar",
                "Whitefield",
                CarType.MINI
        );

        // Simulate driver accepting
        boolean accepted = rideService.acceptRide(ride.getRideId(), d1);
        System.out.println("Ride accepted: " + accepted);
    }
}

