package src;
import java.util.*;

import src.factories.*;
import src.services.PagamentoService;

/**
 * Main Application Class
 * Demonstrates the Factory Method pattern with multiple payment methods
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Pagamento Processing System ===");
        System.out.println("Factory Method Pattern Implementation");
        
        // Create payment service
        PagamentoService service = new PagamentoService();
        
        // Example 1: Credit Card Pagamento
        System.out.println("\n--- Example 1: Credit Card Pagamento ---");
        service.processarPagamento(new FactoryCartaoCredito(), 150.00);
        
        // Example 2: PayPal Pagamento
        System.out.println("\n--- Example 2: PayPal Pagamento ---");
        service.processarPagamento(new FactoryPayPal(), 75.00);
        
        // Example 3: Cryptocurrency Pagamento
        System.out.println("\n--- Example 3: Cryptocurrency Pagamento ---");
        service.processarPagamento(new FactoryCriptomoeda(), 300.00);
        
        // Example 4: Apple Pay Pagamento (Extension)
        System.out.println("\n--- Example 4: Apple Pay Pagamento ---");
        service.processarPagamento(new ApplePayFactory(), 200.00);
        
        // Display statistics
        service.displayStatistics();
        
        // Demonstrate dynamic payment selection
        demonstrateDynamicPaymentSelection(service);
        
        // Demonstrate batch processing
        demonstrateBatchProcessing(service);
        
        // Demonstrate error handling
        demonstrateErrorHandling(service);
        
        // Display final statistics
        System.out.println("\n--- Final Statistics ---");
        service.displayStatistics();
    }
    
    /**
     * Demonstrates dynamic payment method selection
     * 
     * @param service The payment service instance
     */
    private static void demonstrateDynamicPaymentSelection(PagamentoService service) {
        System.out.println("\n--- Dynamic Pagamento Selection ---");
        
        // Simulate user input (in real application, this would be interactive)
        String[] paymentTypes = {"CREDIT_CARD", "PAYPAL", "CRYPTO", "APPLE_PAY"};
        double[] amounts = {100.00, 250.00, 50.00, 175.00};
        
        System.out.println("Simulating user selections:");
        for (int i = 0; i < paymentTypes.length; i++) {
            System.out.println("\nUser selects: " + paymentTypes[i] + " for $" + amounts[i]);
            service.processarPagamentoByType(paymentTypes[i], amounts[i]);
        }
    }
    
    /**
     * Demonstrates batch payment processing
     * 
     * @param service The payment service instance
     */
    private static void demonstrateBatchProcessing(PagamentoService service) {
        System.out.println("\n--- Batch Pagamento Processing ---");
        
        Map<PaymentFactory, Double> batchPayments = new LinkedHashMap<>();
        batchPayments.put(new FactoryCartaoCredito(), 500.00);
        batchPayments.put(new FactoryPayPal(), 300.00);
        batchPayments.put(new FactoryCriptomoeda(), 1000.00);
        batchPayments.put(new ApplePayFactory(), 250.00);
        
        List<String> results = service.processBatchPayments(batchPayments);
        
        System.out.println("Batch Results: " + results);
    }
    
    /**
     * Demonstrates error handling scenarios
     * 
     * @param service The payment service instance
     */
    private static void demonstrateErrorHandling(PagamentoService service) {
        System.out.println("\n--- Error Handling ---");
        
        // Test 1: Invalid amount (negative)
        System.out.println("\nTest 1: Negative amount");
        service.processarPagamento(new FactoryCartaoCredito(), -50.00);
        
        // Test 2: Exceeding limit
        System.out.println("\nTest 2: Amount exceeding limit");
        service.processarPagamento(new FactoryCartaoCredito(), 15000.00);
        
        // Test 3: Invalid payment type
        System.out.println("\nTest 3: Invalid payment type");
        service.processarPagamentoByType("INVALID_TYPE", 100.00);
        
        // Test 4: Invalid card number
        System.out.println("\nTest 4: Invalid card details");
        FactoryCartaoCredito invalidCardFactory = new FactoryCartaoCredito(
            "1234567890", // Invalid card number (too short)
            "John Doe",
            "999",
            "13/25"
        );
        service.processarPagamento(invalidCardFactory, 100.00);
    }
}