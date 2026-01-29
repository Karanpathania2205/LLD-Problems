package ParkingLotDesign;

import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
    }

    public void closeTicket() {
        this.exitTime = LocalDateTime.now();
        parkingSpot.unpark();
    }

    public long getParkedHours() {
        LocalDateTime endTime = (exitTime != null) ? exitTime : LocalDateTime.now();
        return Math.max(1, Duration.between(entryTime, endTime).toHours());
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}

