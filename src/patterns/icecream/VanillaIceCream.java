package patterns.icecream;

class VanillaIceCream implements IceCream {

    @Override
    public String getDescription() {
        return "Vanilla Ice Cream";
    }

    @Override
    public double getPrice() {
        return 2.50;
    }
}
