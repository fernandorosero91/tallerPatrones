package model;

public class Tea extends Beverage {
    public Tea() { 
        description = "Tea"; 
    }
    
    public double cost() {
        return 8000.0; // $8.000 COP
    }

    public void prepare() {
        prepareRecipe();
    }
    
    @Override
    protected void brew() { 
        System.out.println("Steeping tea bag..."); 
    }
    
    @Override
    protected void addExtras() { 
        System.out.println("Adding lemon and honey..."); 
    }
}