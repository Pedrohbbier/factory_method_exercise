package src.factories;
import src.interfaces.Pagamento;

/**
 * Abstract Pagamento Factory
 * Defines the factory method for creating payment instances
 * 
 * @author Pagamento System
 * @version 1.0
 */
public abstract class PaymentFactory {
    
    /**
     * Factory method to create payment instances
     * This method must be implemented by concrete factory classes
     * 
     * @return Pagamento instance of the specific payment type
     */
    public abstract Pagamento createPayment();
    
    /**
     * Template method to process payment creation with logging
     * 
     * @return Pagamento instance with initialization logging
     */
    public Pagamento initializePayment() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Initializing " + getFactoryName() + "...");
        System.out.println("=".repeat(50));
        
        Pagamento payment = createPayment();
        
        System.out.println("→ Pagamento method ready: " + payment.getPaymentType());
        System.out.println();
        
        return payment;
    }
    
    /**
     * Gets the factory name for logging purposes
     * 
     * @return String representing the factory name
     */
    protected abstract String getFactoryName();
    
    /**
     * Validates factory configuration
     * 
     * @return boolean indicating if the factory is properly configured
     */
    public boolean isConfigured() {
        return true; // Default implementation, can be overridden
    }
}