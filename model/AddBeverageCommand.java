package model;

public class AddBeverageCommand implements OrderCommand {
    private Beverage beverage;
    private CoffeeShop coffeeShop;

    public AddBeverageCommand(Beverage beverage, CoffeeShop coffeeShop) {
        this.beverage = beverage;
        this.coffeeShop = coffeeShop;
    }

    @Override
    public void execute() {
        coffeeShop.addOrder(beverage);
    }

    @Override
    public void undo() {
        coffeeShop.removeLastOrder();
    }
}