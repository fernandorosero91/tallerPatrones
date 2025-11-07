package model;

public class HolidayDiscount implements DiscountCalculator {
    @Override
    public double calculateDiscount(double total) {
        return total * 0.8; // 20% discount
    }
    
    @Override
    public String getDiscountName() {
        return "Holiday Discount (20%)";
    }
}