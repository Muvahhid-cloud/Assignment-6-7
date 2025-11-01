package users;

import strategy.*;

public class UserFactory {
    public static User createUser(String name, String type) {
        switch (type.toLowerCase()) {
            case "email":
                return new User(name, new EmailNotification());
            case "sms":
                return new User(name, new SMSNotification());
            case "push":
                return new User(name, new PushNotification());
            default:
                System.out.println("Unknown type, defaulting to Email.");
                return new User(name, new EmailNotification());
        }
    }
}
