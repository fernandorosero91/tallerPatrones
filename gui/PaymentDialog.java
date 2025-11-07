package gui;

import model.PaymentProcessor;
import model.PaymentProcessor.PaymentMethod;
import model.PaymentProcessor.PaymentResult;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.NumberFormat;
import java.util.Locale;

public class PaymentDialog extends JDialog {
    private double totalAmount;
    private PaymentResult paymentResult;
    private boolean paymentCompleted = false;
    private NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
    
    private JComboBox<PaymentMethod> paymentMethodCombo;
    private JTextField amountField;
    private JLabel totalLabel;
    private JLabel changeLabel;
    private JButton payButton;
    private JButton cancelButton;
    
    public PaymentDialog(Frame parent, double totalAmount) {
        super(parent, "Procesamiento de Pago", true);
        this.totalAmount = totalAmount;
        
        initializeDialog();
        layoutComponents();
    }
    
    private void initializeDialog() {
        setSize(450, 350);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        applyModernStyle();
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
    
    private void layoutComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Title
        JLabel titleLabel = new JLabel("💳 Complete su Pago", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(41, 128, 185));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Total amount
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel totalAmountLabel = new JLabel("💰 Monto Total:");
        totalAmountLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        totalAmountLabel.setForeground(new Color(41, 128, 185));
        formPanel.add(totalAmountLabel, gbc);
        
        gbc.gridx = 1; gbc.weightx = 1.0;
        totalLabel = new JLabel(currencyFormat.format(totalAmount));
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(new Color(231, 76, 60));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        formPanel.add(totalLabel, gbc);
        
        // Payment method
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        JLabel methodLabel = new JLabel("💳 Método de Pago:");
        methodLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        methodLabel.setForeground(new Color(41, 128, 185));
        formPanel.add(methodLabel, gbc);
        
        gbc.gridx = 1; gbc.weightx = 1.0;
        paymentMethodCombo = new JComboBox<>(PaymentMethod.values());
        paymentMethodCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        paymentMethodCombo.setBackground(Color.WHITE);
        formPanel.add(paymentMethodCombo, gbc);
        
        // Amount paid
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        JLabel paidLabel = new JLabel("💵 Monto Pagado:");
        paidLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        paidLabel.setForeground(new Color(41, 128, 185));
        formPanel.add(paidLabel, gbc);
        
        gbc.gridx = 1; gbc.weightx = 1.0;
        amountField = new JTextField(currencyFormat.format(totalAmount));
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        amountField.setBackground(Color.WHITE);
        amountField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        formPanel.add(amountField, gbc);
        
        // Change
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        JLabel changeTitleLabel = new JLabel("💸 Cambio:");
        changeTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        changeTitleLabel.setForeground(new Color(41, 128, 185));
        formPanel.add(changeTitleLabel, gbc);
        
        gbc.gridx = 1; gbc.weightx = 1.0;
        changeLabel = new JLabel(currencyFormat.format(0.0));
        changeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        changeLabel.setForeground(new Color(39, 174, 96));
        changeLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        formPanel.add(changeLabel, gbc);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        payButton = createModernButton("✅ Procesar Pago", new Color(39, 174, 96));
        payButton.addActionListener(new PayButtonListener());
        buttonPanel.add(payButton);
        
        cancelButton = createModernButton("❌ Cancelar", new Color(231, 76, 60));
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Add amount field listener to calculate change
        amountField.addActionListener(new PayButtonListener());
    }
    
    private JButton createModernButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 45));
        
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
    
    private class PayButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            processPayment();
        }
    }
    
    private void processPayment() {
        try {
            // Parse amount from currency format
            String amountText = amountField.getText().replaceAll("[^\\d.,]", "");
            double amountPaid = Double.parseDouble(amountText.replace(",", "."));
            PaymentMethod method = (PaymentMethod) paymentMethodCombo.getSelectedItem();
            
            paymentResult = PaymentProcessor.processPayment(amountPaid, totalAmount, method);
            
            if (paymentResult.isSuccessful()) {
                changeLabel.setText(currencyFormat.format(paymentResult.getChange()));
                JOptionPane.showMessageDialog(this, 
                    paymentResult.getMessage(), 
                    "✅ Pago Exitoso", 
                    JOptionPane.INFORMATION_MESSAGE);
                paymentCompleted = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, 
                    paymentResult.getMessage(), 
                    "❌ Pago Fallido", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor ingrese un monto válido", 
                "❌ Entrada Inválida", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public PaymentResult getPaymentResult() {
        return paymentResult;
    }
    
    public boolean isPaymentCompleted() {
        return paymentCompleted;
    }
}