package RideBookingService;

import java.util.ArrayList;
import java.util.List;

class DriverService {
    private final List<Driver> drivers = new ArrayList<>();

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public List<Driver> findAvailableDrivers(CarType type) {
        return drivers.stream()
                .filter(d -> d.getCarType() == type && d.getStatus() == DriverStatus.ONLINE)
                .toList();
    }
}


