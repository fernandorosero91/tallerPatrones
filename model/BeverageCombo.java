package model;

import java.util.ArrayList;
import java.util.List;

public class BeverageCombo extends Beverage {
    private List<Beverage> beverages = new ArrayList<>();

    public void add(Beverage beverage) { 
        beverages.add(beverage); 
    }
    
    public void remove(Beverage beverage) { 
        beverages.remove(beverage); 
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder("Combo: ");
        for (Beverage b : beverages) {
            sb.append(b.getDescription()).append("; ");
        }
        return sb.toString();
    }

    @Override
    public double cost() {
        return beverages.stream().mapToDouble(Beverage::cost).sum();
    }
    
    @Override
    public void prepare() {
        for (Beverage b : beverages) {
            b.prepare();
        }
    }
    
    @Override
    protected void brew() {
        for (Beverage b : beverages) {
            b.brew();
        }
    }
    
    @Override
    protected void addExtras() {
        for (Beverage b : beverages) {
            b.addExtras();
        }
    }
}