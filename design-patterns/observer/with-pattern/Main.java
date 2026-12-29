public class Main {
    public static void main(String[] args) {
        NewsAgency newsAgency = new NewsAgency();
        newsAgency.addSubscriber(new EmailSubscriber());
        newsAgency.addSubscriber(new SMSSubscriber());
        newsAgency.notifyAllUsers("Breaking News!");
    }
}
