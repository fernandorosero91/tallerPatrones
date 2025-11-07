package model;

public abstract class BeverageExtra extends Beverage {
    protected Beverage beverage;
    
    public BeverageExtra(Beverage beverage) {
        this.beverage = beverage;
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription();
    }
    
    @Override
    public void prepare() {
        beverage.prepare();
    }
}