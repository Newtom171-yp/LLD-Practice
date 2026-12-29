class Payment{
    void pay(String method, int amount){
        if(method.equals("card"))
            System.out.println(amount + " by Card");
        else if(method.equals("paypal"))
            System.out.println(amount + " by Paypal");
    }
}