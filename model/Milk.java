package model;

public class Milk extends BeverageExtra {
    
    public Milk(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 1200.0; // $1.200 COP
    }
    
    @Override
    protected void brew() {
        // Milk doesn't brew, delegate to base beverage
    }
    
    @Override
    protected void addExtras() {
        System.out.println("Adding milk...");
    }
}