import facade.NewsPortalFacade;
import news.NewsAgency;
import users.User;
import strategy.EmailNotification;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== NEWS PORTAL SYSTEM ===\n");

        // Create Facade
        NewsAgency agency = new NewsAgency();
        NewsPortalFacade portal = new NewsPortalFacade(agency);

        // Register users (Factory + Observer)
        User nurbol = portal.registerUser("Nurbol", "email");
        User adilbek = portal.registerUser("Adilbek", "sms");
        User ulan = portal.registerUser("Ulan", "push");

        // Publish first article
        portal.publishArticle("Tech Giant Launches New AI", "Zayn", "Technology");

        // Change notification strategy (Strategy Pattern)
        System.out.println("\nAdilbek switches from SMS to Email...\n");
        adilbek.setNotificationStrategy(new EmailNotification());

        // Publish another article
        portal.publishArticle("Breaking: Space Mission Success", "Zayn", "Science");
    }
}
