package facade;

import news.*;
import users.*;

public class NewsPortalFacade {
    private NewsAgency agency;

    public NewsPortalFacade(NewsAgency agency) {
        this.agency = agency;
    }

    public User registerUser(String name, String notificationType) {
        User user = UserFactory.createUser(name, notificationType);
        agency.addSubscriber(user);
        return user;
    }

    public void publishArticle(String title, String author, String category) {
        Article article = new Article.Builder()
                .setTitle(title)
                .setAuthor(author)
                .setCategory(category)
                .build();
        agency.publishArticle(article);
    }
}
