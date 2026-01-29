package RideBookingService;

class NotificationService {

    public void notifyDriver(Driver driver, Ride ride) {
        System.out.println("Notifying driver " + driver.getName() +
                " for ride " + ride.getRideId());
    }

    public void notifyUser(User user, String message) {
        System.out.println("Notify user " + user.getName() + ": " + message);
    }
}

