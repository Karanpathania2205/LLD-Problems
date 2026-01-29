package MovieTicketBookingSystem;

import java.util.List;

class BookingService {

    public Booking createHold(Show show, List<Seat> seats) {
        for (Seat seat : seats) {
            if (!seat.hold()) {
                throw new RuntimeException("Seat not available");
            }
        }
        return new Booking(show, seats);
    }

    public synchronized void confirmBooking(
            Booking booking,
            PaymentStrategy payment
    ) {
        double amount = booking.getSeats().stream()
                .mapToDouble(Seat::getPrice)
                .sum();

        payment.pay(amount);
        booking.getSeats().forEach(Seat::book);
        booking.confirm();
    }
}

