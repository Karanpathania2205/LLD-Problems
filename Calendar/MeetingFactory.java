package Calendar;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

class MeetingFactory {

    private static final int MIN_DURATION_MINUTES = 15;

    public static Meeting createMeeting(
            LocalDateTime start,
            LocalDateTime end,
            List<User> participants
    ) {
        if (start == null || end == null || !end.isAfter(start)) {
            throw new IllegalArgumentException("Invalid time range");
        }

        if (Duration.between(start, end).toMinutes() < MIN_DURATION_MINUTES) {
            throw new IllegalArgumentException("Meeting must be at least 15 minutes");
        }

        if (participants == null || participants.isEmpty()) {
            throw new IllegalArgumentException("Participants required");
        }

        return new Meeting(start, end, participants);
    }
}

