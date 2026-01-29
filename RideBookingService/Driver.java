package RideBookingService;

class Driver {
    private final String driverId;
    private final String name;
    private final CarType carType;
    private DriverStatus status;

    public Driver(String driverId, String name, CarType carType) {
        this.driverId = driverId;
        this.name = name;
        this.carType = carType;
        this.status = DriverStatus.ONLINE;
    }

    public String getDriverId() { return driverId; }
    public String getName() { return name; }
    public CarType getCarType() { return carType; }
    public DriverStatus getStatus() { return status; }

    public void setStatus(DriverStatus status) {
        this.status = status;
    }
}
