package notifications;

public class SmsNotification implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS to " + recipient);
        System.out.println(message);
    }
}