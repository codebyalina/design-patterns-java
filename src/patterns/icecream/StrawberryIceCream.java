package patterns.icecream;

class StrawberryIceCream implements IceCream {

    @Override
    public String getDescription() {
        return "Strawberry Ice Cream";
    }

    @Override
    public double getPrice() {
        return 2.80;
    }
}