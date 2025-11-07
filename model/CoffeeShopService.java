package model;

public class CoffeeShopService {
    private final CoffeeShop coffeeShop;
    private final OrderHistory orderHistory;
    private DiscountCalculator discountCalculator;

    public CoffeeShopService() {
        this.coffeeShop = CoffeeShop.getInstance();
        this.orderHistory = new OrderHistory();
        this.discountCalculator = new NoDiscount();
    }

    public void addBeverage(Beverage beverage) {
        OrderCommand command = new AddBeverageCommand(beverage, coffeeShop);
        orderHistory.execute(command);
    }

    public void undoLastOrder() {
        orderHistory.undo();
    }

    public void setDiscountCalculator(DiscountCalculator discountCalculator) {
        this.discountCalculator = discountCalculator;
    }

    public double getTotalWithDiscount() {
        double total = coffeeShop.getTotal();
        return discountCalculator.calculateDiscount(total);
    }

    public String getDiscountName() {
        return discountCalculator.getDiscountName();
    }

    public void addOrderListener(OrderListener listener) {
        coffeeShop.addListener(listener);
    }

    public void clearOrders() {
        coffeeShop.clearOrders();
        orderHistory.clear();
    }

    // Factory methods
    public Beverage createCoffee() {
        return BeverageMaker.createCoffee();
    }

    public Beverage createTea() {
        return BeverageMaker.createTea();
    }

    public Beverage createHotChocolate() {
        return BeverageMaker.createHotChocolate();
    }

    public Beverage createCoffeeWithExtras() {
        return BeverageMaker.createCoffeeWithExtras();
    }

    public Beverage createTeaWithExtras() {
        return BeverageMaker.createTeaWithExtras();
    }

    public Beverage createHotChocolateWithExtras() {
        return BeverageMaker.createHotChocolateWithExtras();
    }

    public BeverageCombo createMorningCombo() {
        return BeverageMaker.createMorningCombo();
    }

    public BeverageCombo createDessertCombo() {
        return BeverageMaker.createDessertCombo();
    }

    public BeverageCombo createEnergyCombo() {
        return BeverageMaker.createEnergyCombo();
    }
}