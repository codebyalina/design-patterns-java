package patterns.icecream;

public class Main {

    public static void main(String[] args) {

        // Singleton
        IceCreamShop shop = IceCreamShop.getInstance();

        // Factory
        IceCream vanilla = IceCreamFactory.createIceCream("vanilla");
        IceCream chocolate = IceCreamFactory.createIceCream("chocolate");

        // Decorator
        vanilla = new ChocolateGlaze(vanilla);

        chocolate = new ChocolateGlaze(chocolate);
        chocolate = new ChocolateSticks(chocolate);

        // Sell
        shop.sellIceCream(vanilla);
        shop.sellIceCream(chocolate);
    }
}
