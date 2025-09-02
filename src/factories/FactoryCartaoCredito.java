package src.factories;
import src.interfaces.Pagamento;
import src.payments.*;

/**
 * Credit Card Pagamento Factory
 * Concrete factory for creating Credit Card payment instances
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class FactoryCartaoCredito extends PaymentFactory {
    
    private String cardNumber;
    private String cardHolderName;
    private String cvv;
    private String expiryDate;
    
    /**
     * Default constructor
     */
    public FactoryCartaoCredito() {
        // Default values will be used
    }
    
    /**
     * Constructor with card details
     * 
     * @param cardNumber The credit card number
     * @param cardHolderName The name on the card
     * @param cvv The security code
     * @param expiryDate The card expiry date
     */
    public FactoryCartaoCredito(String cardNumber, String cardHolderName, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }
    
    @Override
    public Pagamento createPayment() {
        if (cardNumber != null && cardHolderName != null) {
            return new PagamentoCartaoCredito(cardNumber, cardHolderName, cvv, expiryDate);
        }
        return new PagamentoCartaoCredito();
    }
    
    @Override
    protected String getFactoryName() {
        return "Credit Card Pagamento Factory";
    }
    
    @Override
    public boolean isConfigured() {
        // Check if essential card details are provided
        return cardNumber == null || (cardNumber != null && cardNumber.matches("\\d{16}"));
    }
}