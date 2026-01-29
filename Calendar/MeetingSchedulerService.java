package Calendar;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// can be singelton
class MeetingSchedulerService {

    private final List<MeetingObserver> observers = new ArrayList<>();

    public void addObserver(MeetingObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Meeting meeting, NotificationType type) {
        for (MeetingObserver observer : observers) {
            observer.notify(meeting, type);
        }
    }

    public Meeting scheduleMeeting(
            LocalDateTime start,
            LocalDateTime end,
            List<User> participants
    ) {
        Meeting meeting = MeetingFactory.createMeeting(start, end, participants);

        // 🔐 Lock calendars in deterministic order → avoid deadlock
        participants.stream()
                .map(u -> u.getCalendar())
                .sorted(Comparator.comparingInt(System::identityHashCode))
                .forEach(c -> c.getLock().lock());

        try {
            for (User user : participants) {
                if (user.getCalendar().hasConflict(start, end)) {
                    throw new RuntimeException(
                            "Conflict found for user: " + user.getName()
                    );
                }
            }

            for (User user : participants) {
                user.getCalendar().addMeeting(meeting);
            }

        } finally {
            participants.forEach(u -> u.getCalendar().getLock().unlock());
        }

        notifyObservers(meeting, NotificationType.MEETING_CREATED);
        return meeting;
    }

    public void cancelMeeting(Meeting meeting) {
        meeting.getParticipants()
                .forEach(u -> u.getCalendar().getLock().lock());

        try {
            meeting.cancel();
            for (User user : meeting.getParticipants()) {
                user.getCalendar().removeMeeting(meeting);
            }
        } finally {
            meeting.getParticipants()
                    .forEach(u -> u.getCalendar().getLock().unlock());
        }

        notifyObservers(meeting, NotificationType.MEETING_CANCELLED);
    }

    public void rescheduleMeeting(
            Meeting meeting,
            LocalDateTime newStart,
            LocalDateTime newEnd
    ) {
        cancelMeeting(meeting);

        meeting.reschedule(newStart, newEnd);

        scheduleMeeting(
                newStart,
                newEnd,
                meeting.getParticipants()
        );

        notifyObservers(meeting, NotificationType.MEETING_RESCHEDULED);
    }
}

