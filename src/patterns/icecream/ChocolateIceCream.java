package patterns.icecream;

class ChocolateIceCream implements IceCream {

    @Override
    public String getDescription() {
        return "Chocolate Ice Cream";
    }

    @Override
    public double getPrice() {
        return 3.00;
    }
}