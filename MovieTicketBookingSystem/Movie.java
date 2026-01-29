package MovieTicketBookingSystem;

class Movie {
    private final String movieId;
    private final String name;

    public Movie(String movieId, String name) {
        this.movieId = movieId;
        this.name = name;
    }

    public String getMovieId() { return movieId; }
}

