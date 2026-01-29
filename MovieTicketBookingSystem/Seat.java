package MovieTicketBookingSystem;

abstract class Seat {
    protected final String seatId;
    protected SeatStatus status = SeatStatus.AVAILABLE;

    public Seat(String seatId) {
        this.seatId = seatId;
    }

    public synchronized boolean hold() {
        if (status != SeatStatus.AVAILABLE) return false;
        status = SeatStatus.HELD;
        return true;
    }

    public synchronized boolean book() {
        if (status != SeatStatus.HELD) return false;
        status = SeatStatus.BOOKED;
        return true;
    }

    public synchronized void release() {
        if (status == SeatStatus.HELD) {
            status = SeatStatus.AVAILABLE;
        }
    }

    public abstract double getPrice();
}

