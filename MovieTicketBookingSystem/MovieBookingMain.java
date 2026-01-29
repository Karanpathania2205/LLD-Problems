package MovieTicketBookingSystem;

import java.util.List;

public class MovieBookingMain {
    public static void main(String[] args) {

        Movie movie = new Movie("M1", "Inception");
        CinemaHall cinema = new CinemaHall("C1", "PVR", "Bangalore");

        Screen screen = new Screen("S1", 100);

        List<Seat> seats = List.of(
                new NormalSeat("A1"),
                new PremiumSeat("A2")
        );

        Show show = new Show("SH1", movie.getMovieId(), screen.getScreenId(), seats);

        BookingService bookingService = new BookingService();

        Booking booking = bookingService.createHold(show, seats);
        bookingService.confirmBooking(booking, new CreditCardPayment());

        System.out.println("Booking confirmed!");
    }
}

