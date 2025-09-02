package src.payments;

import java.util.Random;
import src.interfaces.Pagamento;

/**
 * Credit Card Pagamento Implementation
 * Handles credit card payment processing with validation
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class PagamentoCartaoCredito implements Pagamento {
    
    private String cardNumber;
    private String cardHolderName;
    private String cvv;
    private String expiryDate;
    
    /**
     * Constructor for PagamentoCartaoCredito
     */
    public PagamentoCartaoCredito() {
        // Simulate credit card data for demonstration
        this.cardNumber = "4532015112830366"; // Sample valid 16-digit card number
        this.cardHolderName = "John Smith";
        this.cvv = "123";
        this.expiryDate = "12/25";
    }
    
    /**
     * Constructor with parameters
     * 
     * @param cardNumber The credit card number
     * @param cardHolderName The name on the card
     * @param cvv The security code
     * @param expiryDate The card expiry date
     */
    public PagamentoCartaoCredito(String cardNumber, String cardHolderName, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }
    
    @Override
    public String processarPagamento(double amount) {
        System.out.println("=== CREDIT CARD PAYMENT PROCESSING ===");
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("Card Number: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        
        if (!validatePayment(amount)) {
            return "ERROR: Credit card payment failed - Invalid card number or insufficient credit limit";
        }
        
        // Simulate payment processing
        System.out.println("Validating card details...");
        System.out.println("Checking available credit limit...");
        System.out.println("Authorizing transaction...");
        
        // Generate transaction ID
        String transactionId = generateTransactionId();
        
        System.out.println("Transaction approved!");
        return "SUCCESS: Credit card payment of $" + String.format("%.2f", amount) + 
               " processed successfully. Transaction ID: " + transactionId + 
               ". Card: **** " + cardNumber.substring(cardNumber.length() - 4);
    }
    
    @Override
    public boolean validatePayment(double amount) {
        // Validate card number (must be 16 digits)
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            System.out.println("Validation Error: Card number must contain exactly 16 digits");
            return false;
        }
        
        // Luhn algorithm validation (simplified)
        if (!isValidLuhn(cardNumber)) {
            System.out.println("Validation Error: Invalid card number format");
            return false;
        }
        
        // Check CVV
        if (cvv == null || !cvv.matches("\\d{3,4}")) {
            System.out.println("Validation Error: Invalid CVV");
            return false;
        }
        
        // Simulate credit limit check
        double creditLimit = 10000.00; // Simulated credit limit
        if (amount > creditLimit) {
            System.out.println("Validation Error: Amount exceeds credit limit");
            return false;
        }
        
        if (amount <= 0) {
            System.out.println("Validation Error: Invalid amount");
            return false;
        }
        
        System.out.println("✓ Card validation successful");
        return true;
    }
    
    /**
     * Luhn algorithm implementation for card validation
     * 
     * @param cardNumber The card number to validate
     * @return boolean indicating if the card number is valid
     */
    private boolean isValidLuhn(String cardNumber) {
        int sum = 0;
        boolean alternate = false;
        
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Integer.parseInt(cardNumber.substring(i, i + 1));
            
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit = (digit % 10) + 1;
                }
            }
            
            sum += digit;
            alternate = !alternate;
        }
        
        return (sum % 10 == 0);
    }
    
    /**
     * Generates a unique transaction ID
     * 
     * @return String containing the transaction ID
     */
    private String generateTransactionId() {
        return "CC-" + System.currentTimeMillis() + "-" + new Random().nextInt(9999);
    }
    
    @Override
    public String getPaymentType() {
        return "Credit Card";
    }
}