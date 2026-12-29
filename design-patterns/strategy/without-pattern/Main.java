public class Main {
    public static void main(String[] args){
        Payment p = new Payment();
        p.pay("card", 100);
        p.pay("paypal", 200);
    }
}
