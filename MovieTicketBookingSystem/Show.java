package MovieTicketBookingSystem;

import java.util.List;

class Show {
    private final String showId;
    private final String movieId;
    private final String screenId;
    private final List<Seat> seats;

    public Show(String showId, String movieId, String screenId, List<Seat> seats) {
        this.showId = showId;
        this.movieId = movieId;
        this.screenId = screenId;
        this.seats = seats;
    }

    public List<Seat> getSeats() { return seats; }
}

