package Calendar;

import java.time.LocalDateTime;
import java.util.Arrays;

public class CalendarApp {
    public static void main(String[] args) {

        User alice = new User("Alice", "alice@mail.com");
        User bob = new User("Bob", "bob@mail.com");

        MeetingSchedulerService scheduler = new MeetingSchedulerService();
        scheduler.addObserver(new EmailNotificationObserver());

        LocalDateTime start = LocalDateTime.now().plusHours(1);
        LocalDateTime end = start.plusMinutes(30);

        Meeting meeting = scheduler.scheduleMeeting(
                start,
                end,
                Arrays.asList(alice, bob)
        );

        scheduler.cancelMeeting(meeting);
    }
}

