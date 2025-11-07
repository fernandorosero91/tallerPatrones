package model;

public class Coffee extends Beverage {
    public Coffee() { 
        description = "Coffee"; 
    }
    
    public double cost() {
        return 10000.0; // $10.000 COP
    }

    public void prepare() {
        prepareRecipe();
    }
    
    @Override
    protected void brew() { 
        System.out.println("Brewing coffee grounds..."); 
    }
    
    @Override
    protected void addExtras() { 
        System.out.println("Adding sugar and milk..."); 
    }
}