package src.interfaces;
/**
 * Pagamento Interface
 * Defines the contract for all payment methods in the system
 * 
 * @author Pagamento System
 * @version 1.0
 */
public interface Pagamento {
    
    /**
     * Processes the payment transaction
     * 
     * @param amount The transaction amount to be processed
     * @return String containing confirmation message or error details
     */
    String processarPagamento(double amount);
    
    /**
     * Validates the payment method before processing
     * 
     * @param amount The transaction amount to validate
     * @return boolean indicating if the payment method is valid
     */
    boolean validatePayment(double amount);
    
    /**
     * Gets the payment method type
     * 
     * @return String representing the payment method type
     */
    String getPaymentType();
}