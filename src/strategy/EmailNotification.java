package strategy;

public class EmailNotification implements NotificationStrategy {
    @Override
    public void send(String message, String userName) {
        System.out.println("[Email] Sending to " + userName + ": " + message);
    }
}
