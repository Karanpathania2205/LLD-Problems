package RideBookingService;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.List;

class RideService {

    private final Map<String, Ride> rideRepo = new HashMap<>();
    private final DriverService driverService;
    private final NotificationService notificationService;

    public RideService(DriverService driverService, NotificationService notificationService) {
        this.driverService = driverService;
        this.notificationService = notificationService;
    }

    public Ride requestRide(User user, String pickup, String drop, CarType carType) {
        Ride ride = new Ride(
                UUID.randomUUID().toString(),
                user,
                pickup,
                drop,
                carType
        );

        rideRepo.put(ride.getRideId(), ride);

        List<Driver> drivers = driverService.findAvailableDrivers(carType);
        for (Driver d : drivers) {
            notificationService.notifyDriver(d, ride);
        }

        return ride;
    }

    public synchronized boolean acceptRide(String rideId, Driver driver) {
        Ride ride = rideRepo.get(rideId);

        if (ride == null || ride.getStatus() != RideStatus.REQUESTED) {
            return false;
        }

        ride.assignDriver(driver);
        driver.setStatus(DriverStatus.BUSY);

        notificationService.notifyUser(
                ride.getUser(),
                "Driver " + driver.getName() + " accepted your ride"
        );

        FareCalculationStrategy strategy =
                FareStrategyFactory.getStrategy(ride.getCarType());

        double fare = strategy.calculateFare(ride);
        System.out.println("Ride fare: ₹" + fare);

        return true;
    }
}



