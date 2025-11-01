package news;

import users.Subscriber;
import java.util.*;

public class NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();

    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println(subscriber.getName() + " subscribed to the News Portal.");
    }

    public void removeSubscriber(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println(subscriber.getName() + " unsubscribed from the News Portal.");
    }

    public void publishArticle(Article article) {
        System.out.println("\n[NewsAgency] Publishing: " + article.getTitle());
        notifySubscribers(article.getTitle());
    }

    private void notifySubscribers(String articleTitle) {
        for (Subscriber sub : subscribers) {
            sub.update(articleTitle);
        }
    }
}
