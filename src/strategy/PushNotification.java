package strategy;

public class PushNotification implements NotificationStrategy {
    @Override
    public void send(String message, String userName) {
        System.out.println("[Push] Sending to " + userName + ": " + message);
    }
}
