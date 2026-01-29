package MovieTicketBookingSystem;

class NormalSeat extends Seat {
    public NormalSeat(String seatId) {
        super(seatId);
    }

    @Override
    public double getPrice() {
        return 200;
    }
}

