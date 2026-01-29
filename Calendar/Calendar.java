package Calendar;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

class Calendar {
    private final User owner;
    private final List<Meeting> meetings;
    private final ReentrantLock lock;

    public Calendar(User owner) {
        this.owner = owner;
        this.meetings = new ArrayList<>();
        this.lock = new ReentrantLock();
    }

    public ReentrantLock getLock() {
        return lock;
    }

    public boolean hasConflict(LocalDateTime start, LocalDateTime end) {
        for (Meeting m : meetings) {
            if (m.getStatus() == MeetingStatus.SCHEDULED &&
                    start.isBefore(m.getEndTime()) &&
                    end.isAfter(m.getStartTime())) {
                return true;
            }
        }
        return false;
    }

    public void addMeeting(Meeting meeting) {
        meetings.add(meeting);
    }

    public void removeMeeting(Meeting meeting) {
        meetings.remove(meeting);
    }
}

