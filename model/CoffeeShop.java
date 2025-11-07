package model;

import java.util.ArrayList;
import java.util.List;

public class CoffeeShop {
    private static CoffeeShop instance;
    private final List<Beverage> orders = new ArrayList<>();
    private final List<OrderListener> listeners = new ArrayList<>();

    private CoffeeShop() {}

    public static synchronized CoffeeShop getInstance() {
        if (instance == null) {
            instance = new CoffeeShop();
        }
        return instance;
    }

    public void addOrder(Beverage beverage) { 
        orders.add(beverage);
        notifyListeners();
    }
    
    public void removeLastOrder() { 
        if (!orders.isEmpty()) {
            orders.remove(orders.size() - 1);
            notifyListeners();
        }
    }
    
    public void clearOrders() {
        orders.clear();
        notifyListeners();
    }
    
    public List<Beverage> getOrders() { 
        return new ArrayList<>(orders); 
    }

    public double getTotal() {
        return orders.stream().mapToDouble(Beverage::cost).sum();
    }
    
    public int getOrderCount() {
        return orders.size();
    }
    
    // Observer pattern implementation
    public void addListener(OrderListener listener) {
        listeners.add(listener);
    }
    
    public void removeListener(OrderListener listener) {
        listeners.remove(listener);
    }
    
    private void notifyListeners() {
        for (OrderListener listener : listeners) {
            listener.onOrderChanged(getOrders(), getTotal());
        }
    }
}