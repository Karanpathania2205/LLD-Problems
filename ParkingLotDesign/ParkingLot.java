package ParkingLotDesign;

import java.util.*;

public class ParkingLot {

    private final List<ParkingFloor> floors;
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>();

    public ParkingLot(List<ParkingFloor> floors) {
        this.floors = floors;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.getFreeSpot(vehicle);
            if (spot != null) {
                spot.park();
                ParkingTicket ticket = new ParkingTicket(UUID.randomUUID().toString(), vehicle, spot);
                activeTickets.put(vehicle.getVehicleId(), ticket);
                return ticket;
            }
        }
        throw new RuntimeException("No parking spot available");
    }

    public double unparkVehicle(String vehicleId) {
        ParkingTicket ticket = activeTickets.remove(vehicleId);
        if (ticket == null) {
            throw new RuntimeException("Invalid ticket");
        }

        ticket.closeTicket();
        long hours = ticket.getParkedHours();

        PricingStrategy strategy =
                PricingStrategyFactory.getStrategy(ticket.getVehicle().getVehicleType());

        return strategy.calculateFee(hours);
    }
}

