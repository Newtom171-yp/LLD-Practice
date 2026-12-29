interface PaymentStrategy {
    void pay(int amount);
}

class Card implements PaymentStrategy{
    public void pay(int amount){
        System.out.println(amount + " by Card");
    }
}

class PayPal implements PaymentStrategy{
    public void pay(int amount){
        System.out.println(amount + " by PayPal");
    }
}