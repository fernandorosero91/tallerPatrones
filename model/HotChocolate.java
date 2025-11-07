package model;

public class HotChocolate extends Beverage {
    public HotChocolate() { 
        description = "Hot Chocolate"; 
    }
    
    public double cost() {
        return 12000.0; // $12.000 COP
    }

    public void prepare() {
        prepareRecipe();
    }
    
    @Override
    protected void brew() { 
        System.out.println("Mixing chocolate powder with hot milk..."); 
    }
    
    @Override
    protected void addExtras() { 
        System.out.println("Adding marshmallows..."); 
    }
}