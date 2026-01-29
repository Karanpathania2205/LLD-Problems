package Calendar;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

class Meeting {
    private final String meetingId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private final List<User> participants;
    private MeetingStatus status;

    public Meeting(LocalDateTime startTime, LocalDateTime endTime, List<User> participants) {
        this.meetingId = UUID.randomUUID().toString();
        this.startTime = startTime;
        this.endTime = endTime;
        this.participants = participants;
        this.status = MeetingStatus.SCHEDULED;
    }

    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public List<User> getParticipants() { return participants; }
    public MeetingStatus getStatus() { return status; }

    public void cancel() {
        this.status = MeetingStatus.CANCELLED;
    }

    public void reschedule(LocalDateTime newStart, LocalDateTime newEnd) {
        this.startTime = newStart;
        this.endTime = newEnd;
    }
}

