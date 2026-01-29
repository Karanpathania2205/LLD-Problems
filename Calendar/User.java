package Calendar;

import java.util.UUID;

class User {
    private final String userId;
    private final String name;
    private final String email;
    private final Calendar calendar;

    public User(String name, String email) {
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.calendar = new Calendar(this);
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Calendar getCalendar() { return calendar; }
}

