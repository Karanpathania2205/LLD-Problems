package RideBookingService;

class Ride {
    private final String rideId;
    private final User user;
    private Driver driver;
    private final String pickup;
    private final String drop;
    private final CarType carType;
    private RideStatus status;

    public Ride(String rideId, User user, String pickup, String drop, CarType carType) {
        this.rideId = rideId;
        this.user = user;
        this.pickup = pickup;
        this.drop = drop;
        this.carType = carType;
        this.status = RideStatus.REQUESTED;
    }

    public synchronized void assignDriver(Driver driver) {
        this.driver = driver;
        this.status = RideStatus.ACCEPTED;
    }

    public String getRideId() { return rideId; }
    public User getUser() { return user; }
    public Driver getDriver() { return driver; }
    public RideStatus getStatus() { return status; }
    public CarType getCarType() { return carType; }
}
