package gui;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ProductManagerDialog extends JDialog {
    private DatabaseManager dbManager;
    private JTable productTable;
    private JTable extraTable;
    private JTable comboTable;
    private DefaultTableModel productModel;
    private DefaultTableModel extraModel;
    private DefaultTableModel comboModel;
    
    public ProductManagerDialog(Frame parent) {
        super(parent, "Gestión de Productos", true);
        this.dbManager = DatabaseManager.getInstance();
        
        initializeDialog();
        layoutComponents();
        loadTables();
    }
    
    private void initializeDialog() {
        setSize(900, 700);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(true);
    }
    
    private void layoutComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(245, 245, 245));
        
        // Title
        JLabel titleLabel = new JLabel("⚙️ Gestión de Productos y Precios", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 102, 204));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Tabbed pane for different product types
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 12));
        
        // Products tab
        JPanel productsPanel = createProductsPanel();
        tabbedPane.addTab("Bebidas", productsPanel);
        
        // Extras tab
        JPanel extrasPanel = createExtrasPanel();
        tabbedPane.addTab("Complementos", extrasPanel);
        
        // Combos tab
        JPanel combosPanel = createCombosPanel();
        tabbedPane.addTab("Combos", combosPanel);
        
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createProductsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel label = new JLabel("Bebidas Disponibles");
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(label, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Nombre", "Precio (COP)", "Categoría", "Descripción"};
        productModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1 || column == 2 || column == 4; // Only name, price, description editable
            }
        };
        
        productTable = new JTable(productModel);
        productTable.setFont(new Font("Arial", Font.PLAIN, 12));
        productTable.setRowHeight(25);
        productTable.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        productTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        productTable.getColumnModel().getColumn(2).setPreferredWidth(100); // Price
        productTable.getColumnModel().getColumn(3).setPreferredWidth(100); // Category
        productTable.getColumnModel().getColumn(4).setPreferredWidth(200); // Description
        
        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBorder(new EmptyBorder(0, 10, 10, 10));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createExtrasPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel label = new JLabel("Complementos Disponibles");
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(label, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Nombre", "Precio (COP)", "Descripción"};
        extraModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1 || column == 2 || column == 3; // Only name, price, description editable
            }
        };
        
        extraTable = new JTable(extraModel);
        extraTable.setFont(new Font("Arial", Font.PLAIN, 12));
        extraTable.setRowHeight(25);
        extraTable.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        extraTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        extraTable.getColumnModel().getColumn(2).setPreferredWidth(100); // Price
        extraTable.getColumnModel().getColumn(3).setPreferredWidth(200); // Description
        
        JScrollPane scrollPane = new JScrollPane(extraTable);
        scrollPane.setBorder(new EmptyBorder(0, 10, 10, 10));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createCombosPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel label = new JLabel("Combos Disponibles");
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(label, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Nombre", "Precio (COP)", "Descripción"};
        comboModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1 || column == 2 || column == 3; // Only name, price, description editable
            }
        };
        
        comboTable = new JTable(comboModel);
        comboTable.setFont(new Font("Arial", Font.PLAIN, 12));
        comboTable.setRowHeight(25);
        comboTable.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        comboTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        comboTable.getColumnModel().getColumn(2).setPreferredWidth(100); // Price
        comboTable.getColumnModel().getColumn(3).setPreferredWidth(200); // Description
        
        JScrollPane scrollPane = new JScrollPane(comboTable);
        scrollPane.setBorder(new EmptyBorder(0, 10, 10, 10));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panel.setBackground(new Color(245, 245, 245));
        
        JButton saveButton = createModernButton("💾 Guardar Cambios", new Color(0, 153, 76));
        saveButton.addActionListener(e -> saveChanges());
        panel.add(saveButton);
        
        JButton refreshButton = createModernButton("🔄 Actualizar", new Color(0, 102, 204));
        refreshButton.addActionListener(e -> loadTables());
        panel.add(refreshButton);
        
        JButton closeButton = createModernButton("❌ Cerrar", new Color(204, 0, 0));
        closeButton.addActionListener(e -> dispose());
        panel.add(closeButton);
        
        return panel;
    }
    
    private JButton createModernButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void loadTables() {
        loadProducts();
        loadExtras();
        loadCombos();
    }
    
    private void loadProducts() {
        productModel.setRowCount(0);
        List<Product> products = dbManager.getProducts();
        
        for (Product product : products) {
            Object[] row = {
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getCategory(),
                product.getDescription()
            };
            productModel.addRow(row);
        }
    }
    
    private void loadExtras() {
        extraModel.setRowCount(0);
        List<Extra> extras = dbManager.getExtras();
        
        for (Extra extra : extras) {
            Object[] row = {
                extra.getId(),
                extra.getName(),
                extra.getPrice(),
                extra.getDescription()
            };
            extraModel.addRow(row);
        }
    }
    
    private void loadCombos() {
        comboModel.setRowCount(0);
        List<Combo> combos = dbManager.getCombos();
        
        for (Combo combo : combos) {
            Object[] row = {
                combo.getId(),
                combo.getName(),
                combo.getPrice(),
                combo.getDescription()
            };
            comboModel.addRow(row);
        }
    }
    
    private void saveChanges() {
        // Save products
        for (int i = 0; i < productModel.getRowCount(); i++) {
            int id = (Integer) productModel.getValueAt(i, 0);
            String name = (String) productModel.getValueAt(i, 1);
            double price = Double.parseDouble(productModel.getValueAt(i, 2).toString());
            String description = (String) productModel.getValueAt(i, 4);
            
            Product product = new Product(id, name, price, "beverage", description);
            dbManager.updateProduct(product);
        }
        
        // Save extras
        for (int i = 0; i < extraModel.getRowCount(); i++) {
            int id = (Integer) extraModel.getValueAt(i, 0);
            String name = (String) extraModel.getValueAt(i, 1);
            double price = Double.parseDouble(extraModel.getValueAt(i, 2).toString());
            String description = (String) extraModel.getValueAt(i, 3);
            
            Extra extra = new Extra(id, name, price, description);
            dbManager.updateExtra(extra);
        }
        
        // Save combos
        for (int i = 0; i < comboModel.getRowCount(); i++) {
            int id = (Integer) comboModel.getValueAt(i, 0);
            String name = (String) comboModel.getValueAt(i, 1);
            double price = Double.parseDouble(comboModel.getValueAt(i, 2).toString());
            String description = (String) comboModel.getValueAt(i, 3);
            
            Combo combo = new Combo(id, name, price, description);
            dbManager.updateCombo(combo);
        }
        
        JOptionPane.showMessageDialog(this, 
            "✅ Cambios guardados exitosamente", 
            "Éxito", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}