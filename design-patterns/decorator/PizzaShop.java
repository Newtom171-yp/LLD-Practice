//Step 5 : Client Demonstration
public class PizzaShop {
    public static void main(String[] args) {
        System.out.println("===== Decorator Design Pattern =====");

        //Create a plain pizza
        BasePizza pizza1 = new PlainPizza();
        System.out.println("Order 1: " + pizza1.getDescription() + " | Cost: $" + pizza1.getCost());

        //Add topping to the Plain Pizza - Extra Cheese Only
        BasePizza pizza2 = new ExtraCheeseTopping(new PlainPizza());
        System.out.println("Order 2: " + pizza2.getDescription() + " | Cost: $" + pizza2.getCost());

        //Add toppings to the Plain Pizza - Extra Cheese + Veggies
        BasePizza pizza3 = new VeggiesTopping(new ExtraCheeseTopping(new PlainPizza()));
        System.out.println("Order 3: " + pizza3.getDescription() + "    | Cost: $" + pizza3.getCost());

        //Add toppings to the Plain Pizza - Extra Cheese + Pepperoni
        BasePizza pizza4 = new PepperoniTopping(new ExtraCheeseTopping(new PlainPizza()));
        System.out.println("Order 4: " + pizza4.getDescription() + " | Cost: $" + pizza4.getCost());

        //Add toppings to the Plain Pizza - Extra Cheese + Mushroom and Pepperoni
        BasePizza pizza5 = new MushroomTopping(new PepperoniTopping(new ExtraCheeseTopping(new PlainPizza())));
        System.out.println("Order 5: " + pizza5.getDescription() + " | Cost: $" + pizza5.getCost());

        //Farmhouse Pizza
        BasePizza pizza6 = new Farmhouse();
        System.out.println("Order 6: " + pizza6.getDescription() + " | Cost: $" + pizza6.getCost());

        //Farmhouse Pizza with Extra Cheese and Mushroom
        BasePizza pizza7 = new MushroomTopping(new ExtraCheeseTopping(new Farmhouse()));
        System.out.println("Order 7: " + pizza7.getDescription() + " | Cost: $" + pizza7.getCost());

        //Tandoori Paneer Delight
        BasePizza pizza8 = new TandooriPaneerDelight();
        System.out.println("Order 8: " + pizza8.getDescription() + " | Cost: $" + pizza8.getCost());

        //Chicken Dominator
        BasePizza pizza9 = new ChickenDominator();
        System.out.println("Order 9: " + pizza9.getDescription() + " | Cost: $" + pizza9.getCost());

        //Chicken Dominator with Mushroom
        BasePizza pizza10 = new MushroomTopping(new ChickenDominator());
        System.out.println("Order 10: " + pizza10.getDescription() + " | Cost: $" + pizza10.getCost());
    }
}