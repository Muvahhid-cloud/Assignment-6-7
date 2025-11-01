package users;

import strategy.NotificationStrategy;

public class User implements Subscriber {
    private String name;
    private NotificationStrategy notificationStrategy;

    public User(String name, NotificationStrategy notificationStrategy) {
        this.name = name;
        this.notificationStrategy = notificationStrategy;
    }

    @Override
    public void update(String articleTitle) {
        notificationStrategy.send("New Article Published: " + articleTitle, name);
    }

    @Override
    public String getName() {
        return name;
    }

    public void setNotificationStrategy(NotificationStrategy strategy) {
        this.notificationStrategy = strategy;
    }
}
