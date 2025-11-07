package model;

public class BeverageMaker {
    
    public static Beverage createCoffee() {
        return new Coffee();
    }
    
    public static Beverage createTea() {
        return new Tea();
    }
    
    public static Beverage createHotChocolate() {
        return new HotChocolate();
    }
    
    public static Beverage createCoffeeWithExtras() {
        Beverage coffee = new Coffee();
        coffee = new Milk(coffee);
        coffee = new Sugar(coffee);
        return coffee;
    }
    
    public static Beverage createTeaWithExtras() {
        Beverage tea = new Tea();
        tea = new Sugar(tea);
        tea = new Cream(tea);
        return tea;
    }
    
    public static Beverage createHotChocolateWithExtras() {
        Beverage hotChocolate = new HotChocolate();
        hotChocolate = new Cream(hotChocolate);
        hotChocolate = new ChocolateSyrup(hotChocolate);
        return hotChocolate;
    }
    
    // Abstract Factory pattern for combos
    public static BeverageCombo createMorningCombo() {
        BeverageCombo combo = new BeverageCombo();
        combo.add(createCoffeeWithExtras());
        combo.add(createTea());
        return combo;
    }
    
    public static BeverageCombo createDessertCombo() {
        BeverageCombo combo = new BeverageCombo();
        combo.add(createHotChocolateWithExtras());
        combo.add(createCoffeeWithExtras());
        return combo;
    }
    
    public static BeverageCombo createEnergyCombo() {
        BeverageCombo combo = new BeverageCombo();
        combo.add(createCoffee());
        combo.add(createHotChocolate());
        return combo;
    }
}