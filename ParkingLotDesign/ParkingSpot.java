package ParkingLotDesign;

public class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private boolean occupied;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.occupied = false;
    }

    public boolean canPark(Vehicle vehicle) {
        return !occupied && spotType.name().equals(vehicle.getVehicleType().name());
    }

    public void park() {
        this.occupied = true;
    }

    public void unpark() {
        this.occupied = false;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public String getSpotId() {
        return spotId;
    }
}

