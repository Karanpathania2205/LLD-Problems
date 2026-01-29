package StackOverflow;

interface NotificationService {
    void notify(User user, String message);
}

class EmailNotificationService implements NotificationService {
    @Override
    public void notify(User user, String message) {
        System.out.println("📧 Email to " + user.getUserId() + ": " + message);
    }
}

