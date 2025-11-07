package model;

public abstract class Beverage {
    protected String description = "Unknown Beverage";
    
    public String getDescription() {
        return description;
    }
    
    public abstract double cost();
    
    public abstract void prepare();
    
    // Template Method pattern implementation
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addExtras();
    }

    protected void boilWater() { 
        System.out.println("Boiling water..."); 
    }
    
    protected void pourInCup() { 
        System.out.println("Pouring into cup..."); 
    }

    protected abstract void brew();
    protected abstract void addExtras();
}