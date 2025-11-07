package model;

public class Sugar extends BeverageExtra {
    
    public Sugar(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 800.0; // $800 COP
    }
    
    @Override
    protected void brew() {
        // Sugar doesn't brew, delegate to base beverage
    }
    
    @Override
    protected void addExtras() {
        System.out.println("Adding sugar...");
    }
}