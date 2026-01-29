package Calendar;

class EmailNotificationObserver implements MeetingObserver {

    @Override
    public void notify(Meeting meeting, NotificationType type) {
        for (User user : meeting.getParticipants()) {
            System.out.println(
                    "Email to " + user.getEmail() +
                            " | Event: " + type +
                            " | Meeting from " +
                            meeting.getStartTime() + " to " + meeting.getEndTime()
            );
        }
    }
}
