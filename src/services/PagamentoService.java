package src.services;

import java.util.*;
import src.factories.*;
import src.interfaces.Pagamento;

/**
 * Pagamento Service
 * Client class that uses factories to process payments
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class PagamentoService {
    
    private List<String> transactionHistory;
    private Map<String, Double> paymentMethodStats;
    private double totalProcessed;
    
    /**
     * Constructor for PagamentoService
     */
    public PagamentoService() {
        this.transactionHistory = new ArrayList<>();
        this.paymentMethodStats = new HashMap<>();
        this.totalProcessed = 0.0;
    }
    
    /**
     * Processes a payment using the specified factory
     * 
     * @param factory The payment factory to use
     * @param amount The amount to process
     * @return boolean indicating if the payment was successful
     */
    public boolean processarPagamento(PaymentFactory factory, double amount) {
        System.out.println("\n=== Processing Pagamento ===");
        
        // Validate factory configuration
        if (!factory.isConfigured()) {
            System.out.println("ERROR: Pagamento factory is not properly configured");
            return false;
        }
        
        // Create payment instance using factory
        Pagamento payment = factory.initializePayment();
        
        // Process the payment
        String result = payment.processarPagamento(amount);
        
        // Update statistics
        boolean success = result.startsWith("SUCCESS");
        if (success) {
            updateStatistics(payment.getPaymentType(), amount);
            transactionHistory.add(result);
        }
        
        // Display result
        System.out.println("Status: " + (success ? "SUCCESS" : "FAILED"));
        System.out.println(result);
        
        return success;
    }
    
    /**
     * Processes multiple payments in batch
     * 
     * @param payments Map of factories and amounts
     * @return List of results
     */
    public List<String> processBatchPayments(Map<PaymentFactory, Double> payments) {
        List<String> results = new ArrayList<>();
        
        System.out.println("\n=== Batch Pagamento Processing ===");
        System.out.println("Processing " + payments.size() + " payments");
        
        int successCount = 0;
        int failCount = 0;
        
        for (Map.Entry<PaymentFactory, Double> entry : payments.entrySet()) {
            boolean success = processarPagamento(entry.getKey(), entry.getValue());
            if (success) {
                successCount++;
            } else {
                failCount++;
            }
            results.add(success ? "SUCCESS" : "FAILED");
        }
        
        System.out.println("\nBatch Summary: " + successCount + " successful, " + failCount + " failed");
        
        return results;
    }
    
    /**
     * Dynamically selects and processes payment based on user choice
     * 
     * @param paymentType The type of payment method
     * @param amount The amount to process
     * @return boolean indicating if the payment was successful
     */
    public boolean processarPagamentoByType(String paymentType, double amount) {
        PaymentFactory factory = null;
        
        switch (paymentType.toUpperCase()) {
            case "CREDIT_CARD":
            case "CREDIT":
            case "CC":
                factory = new FactoryCartaoCredito();
                break;
            case "PAYPAL":
            case "PP":
                factory = new FactoryPayPal();
                break;
            case "CRYPTOCURRENCY":
            case "CRYPTO":
            case "BTC":
                factory = new FactoryCriptomoeda();
                break;
            case "APPLE_PAY":
            case "APPLE":
            case "AP":
                factory = new ApplePayFactory();
                break;
            default:
                System.out.println("ERROR: Unknown payment type: " + paymentType);
                return false;
        }
        
        return processarPagamento(factory, amount);
    }
    
    /**
     * Updates payment statistics
     * 
     * @param paymentType The type of payment
     * @param amount The amount processed
     */
    private void updateStatistics(String paymentType, double amount) {
        totalProcessed += amount;
        paymentMethodStats.put(paymentType, 
            paymentMethodStats.getOrDefault(paymentType, 0.0) + amount);
    }
    
    
    /**
     * Displays payment statistics
     */
    public void displayStatistics() {
        System.out.println("\n=== Pagamento Statistics ===");
        System.out.println("Total Processed: $" + String.format("%.2f", totalProcessed));
        System.out.println("Total Transactions: " + transactionHistory.size());
        
        System.out.println("\nPayment Method Breakdown:");
        for (Map.Entry<String, Double> entry : paymentMethodStats.entrySet()) {
            System.out.println("  " + entry.getKey() + ": $" + String.format("%.2f", entry.getValue()));
        }
    }
    
    /**
     * Gets the transaction history
     * 
     * @return List of transaction records
     */
    public List<String> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }
    
    /**
     * Gets the total amount processed
     * 
     * @return The total amount processed
     */
    public double getTotalProcessed() {
        return totalProcessed;
    }
}