package MovieTicketBookingSystem;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

class Booking {
    private final String bookingId;
    private final Show show;
    private final List<Seat> seats;
    private BookingStatus status;

    public Booking(Show show, List<Seat> seats) {
        this.bookingId = UUID.randomUUID().toString();
        this.show = show;
        this.seats = seats;
        this.status = BookingStatus.CREATED;
    }

    public void confirm() {
        status = BookingStatus.CONFIRMED;
    }

    public void expire() {
        status = BookingStatus.EXPIRED;
        seats.forEach(Seat::release);
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }
}

