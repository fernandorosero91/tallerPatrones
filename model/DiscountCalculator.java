package model;

public interface DiscountCalculator {
    double calculateDiscount(double total);
    String getDiscountName();
}