package patterns.icecream;

class ChocolateSticks extends IceCreamDecorator {

    public ChocolateSticks(IceCream iceCream) {
        super(iceCream);
    }

    @Override
    public String getDescription() {
        return iceCream.getDescription() + " + Chocolate Sticks";
    }

    @Override
    public double getPrice() {
        return iceCream.getPrice() + 0.50;
    }
}