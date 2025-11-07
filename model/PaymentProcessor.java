package model;

import java.text.NumberFormat;
import java.util.Locale;

public class PaymentProcessor {
    private static final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
    
    public enum PaymentMethod {
        CASH("Efectivo"),
        CREDIT_CARD("Tarjeta de Crédito"),
        DEBIT_CARD("Tarjeta de Débito"),
        MOBILE_PAYMENT("Pago Móvil");
        
        private final String displayName;
        
        PaymentMethod(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    public static class PaymentResult {
        private final boolean successful;
        private final String message;
        private final double change;
        
        public PaymentResult(boolean successful, String message, double change) {
            this.successful = successful;
            this.message = message;
            this.change = change;
        }
        
        public boolean isSuccessful() {
            return successful;
        }
        
        public String getMessage() {
            return message;
        }
        
        public double getChange() {
            return change;
        }
    }
    
    public static PaymentResult processPayment(double amount, double total, PaymentMethod method) {
        if (amount < total) {
            return new PaymentResult(false, "Insufficient payment amount", 0);
        }
        
        double change = amount - total;
        String message = String.format("Pago exitoso via %s", method.getDisplayName());
        
        if (change > 0) {
            message += String.format(". Cambio: %s", currencyFormat.format(change));
        }
        
        return new PaymentResult(true, message, change);
    }
}