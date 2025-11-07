package model;

public class ChocolateSyrup extends BeverageExtra {
    
    public ChocolateSyrup(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Chocolate Syrup";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 2000.0; // $2.000 COP
    }
    
    @Override
    protected void brew() {
        // Chocolate syrup doesn't brew, delegate to base beverage
    }
    
    @Override
    protected void addExtras() {
        System.out.println("Adding chocolate syrup...");
    }
}