public class Main{
    public static void main(String[] args){
        PaymentStrategy card = new Card();
        PaymentStrategy paypal = new PayPal();

        card.pay(100);
        paypal.pay(200);
    }
}