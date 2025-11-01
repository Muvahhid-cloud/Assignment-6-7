package strategy;

public class SMSNotification implements NotificationStrategy {
    @Override
    public void send(String message, String userName) {
        System.out.println("[SMS] Sending to " + userName + ": " + message);
    }
}
