package notifications;

public interface NotificationChannel {
    void send(String recipient, String message);
}