package model;

public class LoyaltyDiscount implements DiscountCalculator {
    @Override
    public double calculateDiscount(double total) {
        return total * 0.9; // 10% discount
    }
    
    @Override
    public String getDiscountName() {
        return "Loyalty Discount (10%)";
    }
}