package MovieTicketBookingSystem;

class CinemaHall {
    private final String cinemaId;
    private final String name;
    private final String city;

    public CinemaHall(String cinemaId, String name, String city) {
        this.cinemaId = cinemaId;
        this.name = name;
        this.city = city;
    }

    public String getCinemaId() { return cinemaId; }
}

