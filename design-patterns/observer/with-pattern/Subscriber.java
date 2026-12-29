import java.util.*;

//Observer
interface Subscriber{
    void update (String news);
}

//Concrete Observer
class EmailSubscriber implements Subscriber{
    public void update(String news){
        System.out.println("Email " + news);
    }
}

class SMSSubscriber implements Subscriber{
    public void update(String news){
        System.out.println("SMS " + news);
    }
}

class NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();

    public void addSubscriber(Subscriber subscriber){
        subscribers.add(subscriber);
    }

    public void notifyAllUsers(String news){
        for(Subscriber subscriber : subscribers){
            subscriber.update(news);
        }
    }
}