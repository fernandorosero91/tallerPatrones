package model;

import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static DatabaseManager instance;
    private List<Product> products;
    private List<Extra> extras;
    private List<Combo> combos;
    
    private DatabaseManager() {
        initializeData();
    }
    
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }
    
    private void initializeData() {
        products = new ArrayList<>();
        extras = new ArrayList<>();
        combos = new ArrayList<>();
        
        // Insert default products
        products.add(new Product(1, "Café", 10000.0, "beverage", "Café recién preparado"));
        products.add(new Product(2, "Té", 8000.0, "beverage", "Té aromático"));
        products.add(new Product(3, "Chocolate Caliente", 12000.0, "beverage", "Chocolate caliente cremoso"));
        
        // Insert default extras
        extras.add(new Extra(1, "Leche", 1200.0, "Leche fresca"));
        extras.add(new Extra(2, "Azúcar", 800.0, "Azúcar refinada"));
        extras.add(new Extra(3, "Crema", 1600.0, "Crema batida"));
        extras.add(new Extra(4, "Sirope de Chocolate", 2000.0, "Sirope de chocolate belga"));
        
        // Insert default combos
        combos.add(new Combo(1, "Combo Mañanero", 20000.0, "Café con leche y azúcar + Té"));
        combos.add(new Combo(2, "Combo Postre", 25000.0, "Chocolate caliente con crema + Café con extras"));
        combos.add(new Combo(3, "Combo Energía", 22000.0, "Café doble + Chocolate caliente"));
    }
    
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }
    
    public List<Extra> getExtras() {
        return new ArrayList<>(extras);
    }
    
    public List<Combo> getCombos() {
        return new ArrayList<>(combos);
    }
    
    public void updateProduct(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == product.getId()) {
                products.set(i, product);
                break;
            }
        }
    }
    
    public void updateExtra(Extra extra) {
        for (int i = 0; i < extras.size(); i++) {
            if (extras.get(i).getId() == extra.getId()) {
                extras.set(i, extra);
                break;
            }
        }
    }
    
    public void updateCombo(Combo combo) {
        for (int i = 0; i < combos.size(); i++) {
            if (combos.get(i).getId() == combo.getId()) {
                combos.set(i, combo);
                break;
            }
        }
    }
    
    public void close() {
        // No resources to close for in-memory implementation
    }
}