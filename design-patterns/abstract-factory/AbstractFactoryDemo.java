//Step 7 : Client Application
public class AbstractFactoryDemo {
    public static void main(String[] args){
        System.out.println("=====Abstract Factory Design Pattern=====");

        //Get Factory Provide
        CarFactoryProvider carFactoryProvider = new CarFactoryProvider();

        //Get Economy Car Factory
        CarFactory economyCar = carFactoryProvider.getCarFactory(CarType.ECONOMY, "Honda");
        economyCar.produceCompleteVehicle();

        //Get Luxury Car Factory
        CarFactory luxuryCar = carFactoryProvider.getCarFactory(CarType.LUXURY, "BMW");
        luxuryCar.produceCompleteVehicle();

        //Get Premium Car Factory
        CarFactory premiumCar = carFactoryProvider.getCarFactory(CarType.PREMIUM, "Mercedes");
        premiumCar.produceCompleteVehicle();
    }
}