package model;

public class Cream extends BeverageExtra {
    
    public Cream(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Cream";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 1600.0; // $1.600 COP
    }
    
    @Override
    protected void brew() {
        // Cream doesn't brew, delegate to base beverage
    }
    
    @Override
    protected void addExtras() {
        System.out.println("Adding cream...");
    }
}