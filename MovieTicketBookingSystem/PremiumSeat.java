package MovieTicketBookingSystem;

class PremiumSeat extends Seat {
    public PremiumSeat(String seatId) {
        super(seatId);
    }

    @Override
    public double getPrice() {
        return 300;
    }
}

