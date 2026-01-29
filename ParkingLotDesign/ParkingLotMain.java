package ParkingLotDesign;

import java.util.Arrays;

public class ParkingLotMain {
    public static void main(String[] args) throws InterruptedException {

        ParkingSpot carSpot = new ParkingSpot("C1", SpotType.CAR);
        ParkingSpot bikeSpot = new ParkingSpot("B1", SpotType.BIKE);

        ParkingFloor floor1 = new ParkingFloor(1, Arrays.asList(carSpot, bikeSpot));
        ParkingLot parkingLot = new ParkingLot(Arrays.asList(floor1));

        Vehicle car = new Vehicle("V1", VehicleType.CAR);

        ParkingTicket ticket = parkingLot.parkVehicle(car);
        Thread.sleep(2000);

        double fee = parkingLot.unparkVehicle(car.getVehicleId());
        System.out.println("Parking Fee: " + fee);
    }
}

