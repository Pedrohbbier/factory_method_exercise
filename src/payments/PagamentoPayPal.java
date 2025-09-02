package src.payments;

import java.util.*;
import src.interfaces.Pagamento;

/**
 * PayPal Pagamento Implementation
 * Handles PayPal payment processing with email validation
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class PagamentoPayPal implements Pagamento {
    
    private String email;
    private String password;
    private Map<String, Double> registeredAccounts;
    private Map<String, String> accountNames;
    
    /**
     * Constructor for PagamentoPayPal
     */
    public PagamentoPayPal() {
        this.email = "user@example.com";
        this.password = "securePassword123";
        initializeAccounts();
    }
    
    /**
     * Constructor with parameters
     * 
     * @param email The PayPal account email
     * @param password The account password
     */
    public PagamentoPayPal(String email, String password) {
        this.email = email;
        this.password = password;
        initializeAccounts();
    }
    
    /**
     * Initializes mock PayPal accounts for demonstration
     */
    private void initializeAccounts() {
        registeredAccounts = new HashMap<>();
        accountNames = new HashMap<>();
        
        // Simulate registered PayPal accounts with balances
        registeredAccounts.put("user@example.com", 5000.00);
        registeredAccounts.put("john.doe@email.com", 3000.00);
        registeredAccounts.put("jane.smith@email.com", 7500.00);
        registeredAccounts.put("business@company.com", 15000.00);
        
        accountNames.put("user@example.com", "User Account");
        accountNames.put("john.doe@email.com", "John Doe");
        accountNames.put("jane.smith@email.com", "Jane Smith");
        accountNames.put("business@company.com", "Business Account");
    }
    
    @Override
    public String processarPagamento(double amount) {
        System.out.println("=== PAYPAL PAYMENT PROCESSING ===");
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("PayPal Account: " + email);
        
        if (!validatePayment(amount)) {
            return "ERROR: PayPal payment failed - Account validation error or insufficient funds";
        }
        
        // Simulate payment processing
        System.out.println("Authenticating PayPal account...");
        System.out.println("Checking account balance...");
        System.out.println("Processing PayPal transaction...");
        
        // Update balance
        double currentBalance = registeredAccounts.get(email);
        registeredAccounts.put(email, currentBalance - amount);
        
        // Generate transaction ID
        String transactionId = generateTransactionId();
        
        System.out.println("PayPal payment authorized!");
        System.out.println("Remaining balance: $" + String.format("%.2f", registeredAccounts.get(email)));
        
        return "SUCCESS: PayPal payment of $" + String.format("%.2f", amount) + 
               " processed successfully. Transaction ID: " + transactionId + 
               ". Account: " + email + 
               ". Remaining balance: $" + String.format("%.2f", registeredAccounts.get(email));
    }
    
    @Override
    public boolean validatePayment(double amount) {
        // Validate email format
        if (!isValidEmail(email)) {
            System.out.println("Validation Error: Invalid email format");
            return false;
        }
        
        // Check if PayPal account is linked
        if (!isPayPalAccountLinked(email)) {
            System.out.println("Validation Error: Email is not linked to a PayPal account");
            return false;
        }
        
        // Check account balance
        double balance = registeredAccounts.get(email);
        if (amount > balance) {
            System.out.println("Validation Error: Insufficient PayPal balance");
            System.out.println("Available balance: $" + String.format("%.2f", balance));
            return false;
        }
        
        if (amount <= 0) {
            System.out.println("Validation Error: Invalid amount");
            return false;
        }
        
        // Simulate two-factor authentication
        System.out.println("✓ Two-factor authentication verified");
        System.out.println("✓ PayPal account validation successful");
        System.out.println("✓ Account holder: " + accountNames.get(email));
        
        return true;
    }
    
    /**
     * Validates email format
     * 
     * @param email The email to validate
     * @return boolean indicating if the email format is valid
     */
    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    
    /**
     * Checks if the email is linked to a PayPal account
     * 
     * @param email The email to check
     * @return boolean indicating if the account is linked
     */
    private boolean isPayPalAccountLinked(String email) {
        // Simulate checking if email is linked to PayPal
        return registeredAccounts.containsKey(email);
    }
    
    /**
     * Generates a unique transaction ID
     * 
     * @return String containing the transaction ID
     */
    private String generateTransactionId() {
        return "PP-" + System.currentTimeMillis() + "-" + new Random().nextInt(9999);
    }
    
    @Override
    public String getPaymentType() {
        return "PayPal";
    }
    
    /**
     * Gets the current balance for demonstration purposes
     * 
     * @return The current account balance
     */
    public double getBalance() {
        return registeredAccounts.getOrDefault(email, 0.0);
    }
}