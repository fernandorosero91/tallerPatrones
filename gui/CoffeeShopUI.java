package gui;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CoffeeShopUI extends JFrame implements OrderListener {
    private JComboBox<String> beverageBox;
    private JComboBox<String> discountBox;
    private JComboBox<String> comboBox;
    private JButton addButton;
    private JButton addComboButton;
    private JButton undoButton;
    private JButton clearButton;
    private JButton paymentButton;
    private JButton receiptButton;
    private JButton manageProductsButton;
    private JTextArea orderArea;
    private JLabel totalLabel;
    private JLabel discountLabel;
    private JLabel itemCountLabel;
    private JPanel statusPanel;
    private JLabel statusLabel;
    
    private CoffeeShopService coffeeShopService;
    private DatabaseManager dbManager;
    private Color primaryColor = new Color(41, 128, 185);
    private Color successColor = new Color(39, 174, 96);
    private Color dangerColor = new Color(231, 76, 60);
    private Color warningColor = new Color(241, 196, 15);
    private Color darkBg = new Color(44, 62, 80);
    private Color lightBg = new Color(236, 240, 241);
    private NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public CoffeeShopUI() {
        coffeeShopService = new CoffeeShopService();
        dbManager = DatabaseManager.getInstance();
        coffeeShopService.addOrderListener(this);
        
        initializeUI();
        applyModernStyle();
        loadProductsFromDatabase();
    }

    private void initializeUI() {
        setTitle("☕ Sistema Avanzado de Cafetería");
        setSize(1200, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(lightBg);
        
        // Top panel for controls
        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // Center panel with split view
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(700);
        splitPane.setResizeWeight(0.65);
        splitPane.setBackground(lightBg);
        
        JPanel orderPanel = createOrderPanel();
        JPanel statusPanel = createStatusPanel();
        
        splitPane.setLeftComponent(orderPanel);
        splitPane.setRightComponent(statusPanel);
        
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        // Bottom panel for status
        JPanel bottomPanel = createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void applyModernStyle() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                SwingUtilities.updateComponentTreeUI(this);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    private void loadProductsFromDatabase() {
        // Load products from database and update combo boxes
        beverageBox.removeAllItems();
        comboBox.removeAllItems();
        
        List<Product> products = dbManager.getProducts();
        for (Product product : products) {
            beverageBox.addItem(product.getName());
        }
        
        List<Combo> combos = dbManager.getCombos();
        for (Combo combo : combos) {
            comboBox.addItem(combo.getName());
        }
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(darkBg);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2),
            "⚙️ Configuración del Pedido",
            0, 0, new Font("Segoe UI", Font.BOLD, 14), primaryColor));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Beverage selection
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createLabeledComponent("🥤 Bebida:", beverageBox = new JComboBox<>()), gbc);
        
        // Combo selection
        gbc.gridx = 1;
        panel.add(createLabeledComponent("🎁 Combos:", comboBox = new JComboBox<>()), gbc);
        
        // Discount selection
        gbc.gridx = 2;
        panel.add(createLabeledComponent("🏷️ Descuento:", discountBox = new JComboBox<>(new String[]{
            "Sin Descuento", "Descuento Lealtad (10%)", "Descuento Festivo (20%)"})), gbc);
        discountBox.addActionListener(e -> selectDiscount());
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(darkBg);
        
        addButton = createModernButton("➕ Agregar Bebida", primaryColor);
        addButton.addActionListener(e -> addBeverage());
        buttonPanel.add(addButton);
        
        addComboButton = createModernButton("🎯 Agregar Combo", new Color(0, 128, 128));
        addComboButton.addActionListener(e -> addCombo());
        buttonPanel.add(addComboButton);
        
        undoButton = createModernButton("↩️ Deshacer", warningColor);
        undoButton.addActionListener(e -> undoLastOrder());
        buttonPanel.add(undoButton);
        
        clearButton = createModernButton("🗑️ Limpiar Todo", dangerColor);
        clearButton.addActionListener(e -> clearOrders());
        buttonPanel.add(clearButton);
        
        manageProductsButton = createModernButton("⚙️ Gestionar Productos", new Color(142, 68, 173));
        manageProductsButton.addActionListener(e -> openProductManager());
        buttonPanel.add(manageProductsButton);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 3;
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createLabeledComponent(String label, JComponent component) {
        JPanel panel = new JPanel(new BorderLayout(5, 0));
        panel.setBackground(darkBg);
        
        JLabel labelComponent = new JLabel(label);
        labelComponent.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelComponent.setForeground(Color.WHITE);
        panel.add(labelComponent, BorderLayout.NORTH);
        
        component.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        component.setBackground(new Color(52, 73, 94));
        component.setForeground(Color.WHITE);
        panel.add(component, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton createModernButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 40));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
                button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
                button.setBorder(null);
            }
        });
        
        return button;
    }

    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2),
            "📋 Detalles del Pedido",
            0, 0, new Font("Segoe UI", Font.BOLD, 14), primaryColor));
        panel.setBackground(Color.WHITE);
        
        orderArea = new JTextArea(25, 50);
        orderArea.setEditable(false);
        orderArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        orderArea.setBackground(new Color(248, 248, 248));
        orderArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        orderArea.setForeground(darkBg);
        
        JScrollPane scrollPane = new JScrollPane(orderArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createStatusPanel() {
        statusPanel = new JPanel(new BorderLayout(10, 10));
        statusPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 2),
            "📊 Resumen del Pedido",
            0, 0, new Font("Segoe UI", Font.BOLD, 14), primaryColor));
        statusPanel.setBackground(Color.WHITE);
        
        // Summary info
        JPanel summaryPanel = new JPanel(new GridLayout(5, 1, 5, 15));
        summaryPanel.setBackground(Color.WHITE);
        
        itemCountLabel = new JLabel("📦 Artículos: 0", SwingConstants.LEFT);
        itemCountLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        itemCountLabel.setIcon(createColorIcon(successColor, 20));
        summaryPanel.add(itemCountLabel);
        
        discountLabel = new JLabel("🏷️ Descuento: Sin Descuento", SwingConstants.LEFT);
        discountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        discountLabel.setForeground(warningColor);
        discountLabel.setIcon(createColorIcon(warningColor, 16));
        summaryPanel.add(discountLabel);
        
        totalLabel = new JLabel("💰 Total: $0", SwingConstants.LEFT);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        totalLabel.setForeground(successColor);
        totalLabel.setIcon(createColorIcon(successColor, 24));
        summaryPanel.add(totalLabel);
        
        statusPanel.add(summaryPanel, BorderLayout.NORTH);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new GridLayout(3, 1, 5, 15));
        actionPanel.setBackground(Color.WHITE);
        
        paymentButton = createModernButton("💳 Procesar Pago", successColor);
        paymentButton.addActionListener(e -> processPayment());
        paymentButton.setPreferredSize(new Dimension(250, 50));
        actionPanel.add(paymentButton);
        
        receiptButton = createModernButton("🧾 Imprimir Recibo", primaryColor);
        receiptButton.addActionListener(e -> printReceipt());
        receiptButton.setPreferredSize(new Dimension(250, 50));
        actionPanel.add(receiptButton);
        
        JButton statsButton = createModernButton("📈 Ver Estadísticas", new Color(52, 152, 219));
        statsButton.addActionListener(e -> showStatistics());
        statsButton.setPreferredSize(new Dimension(250, 50));
        actionPanel.add(statsButton);
        
        statusPanel.add(actionPanel, BorderLayout.CENTER);
        
        return statusPanel;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(darkBg);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(primaryColor, 1),
            "🔔 Estado del Sistema",
            0, 0, new Font("Segoe UI", Font.BOLD, 12), primaryColor));
        
        statusLabel = new JLabel("🟢 Sistema listo para tomar tu pedido ☕", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.add(statusLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private ImageIcon createColorIcon(Color color, int size) {
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(color);
        g2d.fillOval(0, 0, size, size);
        g2d.dispose();
        return new ImageIcon(image);
    }

    private void addBeverage() {
        String selected = (String) beverageBox.getSelectedItem();
        if (selected == null) return;
        
        // Find product in database
        List<Product> products = dbManager.getProducts();
        Product selectedProduct = null;
        for (Product product : products) {
            if (product.getName().equals(selected)) {
                selectedProduct = product;
                break;
            }
        }
        
        if (selectedProduct != null) {
            // Create beverage based on product
            Beverage beverage = createBeverageFromProduct(selectedProduct);
            coffeeShopService.addBeverage(beverage);
            updateStatus("✅ Bebida agregada: " + selected, successColor);
        }
    }
    
    private Beverage createBeverageFromProduct(Product product) {
        // Create beverage based on product name
        switch (product.getName()) {
            case "Café":
                return new Coffee();
            case "Té":
                return new Tea();
            case "Chocolate Caliente":
                return new HotChocolate();
            default:
                return new Coffee(); // Default
        }
    }

    private void addCombo() {
        String selected = (String) comboBox.getSelectedItem();
        if (selected == null) return;
        
        // Find combo in database
        List<Combo> combos = dbManager.getCombos();
        Combo selectedCombo = null;
        for (Combo combo : combos) {
            if (combo.getName().equals(selected)) {
                selectedCombo = combo;
                break;
            }
        }
        
        if (selectedCombo != null) {
            // Create combo based on selection
            BeverageCombo combo = createComboFromSelection(selectedCombo);
            coffeeShopService.addBeverage(combo);
            updateStatus("✅ Combo agregado: " + selected, successColor);
        }
    }
    
    private BeverageCombo createComboFromSelection(Combo combo) {
        BeverageCombo beverageCombo = new BeverageCombo();
        
        // Add items based on combo name
        if (combo.getName().contains("Mañanero")) {
            beverageCombo.add(new Coffee());
            beverageCombo.add(new Tea());
        } else if (combo.getName().contains("Postre")) {
            beverageCombo.add(new HotChocolate());
            beverageCombo.add(new Coffee());
        } else if (combo.getName().contains("Energía")) {
            beverageCombo.add(new Coffee());
            beverageCombo.add(new HotChocolate());
        }
        
        return beverageCombo;
    }

    private void undoLastOrder() {
        coffeeShopService.undoLastOrder();
        updateStatus("⚠️ Último pedido eliminado", warningColor);
    }

    private void clearOrders() {
        int result = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de que desea limpiar todos los pedidos?", 
            "Confirmar Limpieza", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (result == JOptionPane.YES_OPTION) {
            coffeeShopService.clearOrders();
            orderArea.setText("");
            updateStatus("🗑️ Todos los pedidos eliminados", dangerColor);
        }
    }
    
    private void openProductManager() {
        ProductManagerDialog managerDialog = new ProductManagerDialog(this);
        managerDialog.setVisible(true);
        loadProductsFromDatabase(); // Reload products after closing manager
    }
    
    private void showStatistics() {
        List<Beverage> orders = CoffeeShop.getInstance().getOrders();
        if (orders.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No hay pedidos para mostrar estadísticas", 
                "Sin Datos", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder stats = new StringBuilder();
        stats.append("📈 ESTADÍSTICAS DEL PEDIDO\n");
        stats.append("=====================================\n");
        stats.append(String.format("Total de artículos: %d\n", orders.size()));
        stats.append(String.format("Subtotal: %s\n", currencyFormat.format(CoffeeShop.getInstance().getTotal())));
        stats.append(String.format("Descuento aplicado: %s\n", coffeeShopService.getDiscountName()));
        stats.append(String.format("Total final: %s\n", currencyFormat.format(coffeeShopService.getTotalWithDiscount())));
        stats.append(String.format("Promedio por artículo: %s\n", 
            currencyFormat.format(coffeeShopService.getTotalWithDiscount() / orders.size())));
        
        JOptionPane.showMessageDialog(this, stats.toString(), 
            "Estadísticas del Pedido", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void processPayment() {
        double total = coffeeShopService.getTotalWithDiscount();
        if (total == 0) {
            JOptionPane.showMessageDialog(this, 
                "No hay artículos en el pedido para pagar", 
                "Pedido Vacío", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        PaymentDialog paymentDialog = new PaymentDialog(this, total);
        paymentDialog.setVisible(true);
        
        if (paymentDialog.isPaymentCompleted()) {
            updateStatus("💳 ¡Pago procesado exitosamente!", successColor);
            JOptionPane.showMessageDialog(this, 
                "¡Gracias por tu compra!\n" + paymentDialog.getPaymentResult().getMessage(), 
                "Pago Completo", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Clear order after successful payment
            coffeeShopService.clearOrders();
        }
    }
    
    private void printReceipt() {
        List<Beverage> orders = CoffeeShop.getInstance().getOrders();
        if (orders.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No hay artículos para imprimir recibo", 
                "Pedido Vacío", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        StringBuilder receipt = new StringBuilder();
        receipt.append("=====================================\n");
        receipt.append("     ☕ CAFETERÍA AVANZADA ☕\n");
        receipt.append("=====================================\n");
        receipt.append("Fecha: ").append(new java.util.Date()).append("\n");
        receipt.append("=====================================\n");
        
        for (int i = 0; i < orders.size(); i++) {
            Beverage beverage = orders.get(i);
            receipt.append(String.format("%d. %s\n", i + 1, beverage.getDescription()));
            receipt.append(String.format("   Precio: %s\n", currencyFormat.format(beverage.cost())));
        }
        
        receipt.append("=====================================\n");
        receipt.append(String.format("Subtotal: %s\n", currencyFormat.format(CoffeeShop.getInstance().getTotal())));
        receipt.append(String.format("Descuento: %s\n", coffeeShopService.getDiscountName()));
        
        double totalWithDiscount = coffeeShopService.getTotalWithDiscount();
        double discountAmount = CoffeeShop.getInstance().getTotal() - totalWithDiscount;
        
        if (discountAmount > 0) {
            receipt.append(String.format("Ahorro: %s\n", currencyFormat.format(discountAmount)));
        }
        
        receipt.append(String.format("TOTAL: %s\n", currencyFormat.format(totalWithDiscount)));
        receipt.append("=====================================\n");
        receipt.append("   ¡Gracias por tu visita!   ☕\n");
        receipt.append("=====================================\n");
        
        JOptionPane.showMessageDialog(this, receipt.toString(), 
            "Recibo de Compra", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateStatus(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
        
        // Reset status after 3 seconds
        Timer timer = new Timer(3000, e -> {
            statusLabel.setText("🟢 Sistema listo para tomar tu pedido ☕");
            statusLabel.setForeground(Color.WHITE);
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void selectDiscount() {
        String selected = (String) discountBox.getSelectedItem();
        DiscountCalculator discountCalculator;
        
        switch (selected) {
            case "Descuento Lealtad (10%)":
                discountCalculator = new LoyaltyDiscount();
                break;
            case "Descuento Festivo (20%)":
                discountCalculator = new HolidayDiscount();
                break;
            default:
                discountCalculator = new NoDiscount();
                break;
        }
        
        coffeeShopService.setDiscountCalculator(discountCalculator);
        updateDisplay();
    }

    @Override
    public void onOrderChanged(List<Beverage> orders, double total) {
        updateDisplay();
    }

    private void updateDisplay() {
        List<Beverage> orders = CoffeeShop.getInstance().getOrders();
        StringBuilder sb = new StringBuilder();
        
        if (orders.isEmpty()) {
            sb.append("🛒 No hay pedidos aún.\n\n");
            sb.append("➡️ Agrega bebidas o combos para comenzar!\n");
            sb.append("☕ ¡Disfruta de tu experiencia cafetera! ☕\n\n");
            sb.append("💡 Tip: Usa el botón 'Gestionar Productos' para personalizar precios");
        } else {
            sb.append(String.format("%-45s %15s%n", "ARTÍCULO", "PRECIO"));
            sb.append("=================================================\n");
            
            double subtotal = 0;
            for (int i = 0; i < orders.size(); i++) {
                Beverage beverage = orders.get(i);
                double price = beverage.cost();
                subtotal += price;
                
                String description = beverage.getDescription();
                if (description.length() > 43) {
                    description = description.substring(0, 40) + "...";
                }
                
                sb.append(String.format("%d. %-43s %13s%n", 
                    i + 1, description, currencyFormat.format(price)));
            }
            
            sb.append("=================================================\n");
            sb.append(String.format("%-45s %15s%n", "SUBTOTAL:", currencyFormat.format(subtotal)));
            sb.append(String.format("%-45s %15s%n", "DESCUENTO:", coffeeShopService.getDiscountName()));
            
            double totalWithDiscount = coffeeShopService.getTotalWithDiscount();
            double discountAmount = subtotal - totalWithDiscount;
            
            if (discountAmount > 0) {
                sb.append(String.format("%-45s -%14s%n", "AHORRO:", currencyFormat.format(discountAmount)));
            }
            
            sb.append(String.format("%-45s %15s%n", "TOTAL A PAGAR:", currencyFormat.format(totalWithDiscount)));
            sb.append("=================================================\n");
        }
        
        orderArea.setText(sb.toString());
        
        // Update summary panel
        double totalWithDiscount = coffeeShopService.getTotalWithDiscount();
        totalLabel.setText("💰 Total: " + currencyFormat.format(totalWithDiscount));
        discountLabel.setText("🏷️ Descuento: " + coffeeShopService.getDiscountName());
        itemCountLabel.setText(String.format("📦 Artículos: %d", orders.size()));
        
        // Enable/disable payment button based on order status
        paymentButton.setEnabled(!orders.isEmpty());
        receiptButton.setEnabled(!orders.isEmpty());
    }
}