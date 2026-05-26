package patterns.icecream;

class ChocolateGlaze extends IceCreamDecorator {

    public ChocolateGlaze(IceCream iceCream) {
        super(iceCream);
    }

    @Override
    public String getDescription() {
        return iceCream.getDescription() + " + Chocolate Glaze";
    }

    @Override
    public double getPrice() {
        return iceCream.getPrice() + 0.70;
    }
}