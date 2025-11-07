package model;

import java.util.List;

public interface OrderListener {
    void onOrderChanged(List<Beverage> orders, double total);
}