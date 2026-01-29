package MovieTicketBookingSystem;

class Screen {
    private final String screenId;
    private final int capacity;

    public Screen(String screenId, int capacity) {
        this.screenId = screenId;
        this.capacity = capacity;
    }

    public String getScreenId() { return screenId; }
}

