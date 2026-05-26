package patterns.icecream;

class IceCreamShop {

    private static IceCreamShop instance;

    // private constructor
    private IceCreamShop() {
        System.out.println("Ice cream shop opened!");
    }

    public static IceCreamShop getInstance() {

        if (instance == null) {
            instance = new IceCreamShop();
        }

        return instance;
    }

    public void sellIceCream(IceCream iceCream) {

        System.out.println("Order:");
        System.out.println(iceCream.getDescription());
        System.out.println("Price: " + iceCream.getPrice() + " lv.");
        System.out.println();
    }
}