package model;

public class NoDiscount implements DiscountCalculator {
    @Override
    public double calculateDiscount(double total) {
        return total;
    }
    
    @Override
    public String getDiscountName() {
        return "No Discount";
    }
}