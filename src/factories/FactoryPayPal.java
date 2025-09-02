package src.factories;
import src.interfaces.Pagamento;
import src.payments.*;

/**
 * PayPal Pagamento Factory
 * Concrete factory for creating PayPal payment instances
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class FactoryPayPal extends PaymentFactory {
    
    private String email;
    private String password;
    
    /**
     * Default constructor
     */
    public FactoryPayPal() {
        // Default values will be used
    }
    
    /**
     * Constructor with PayPal credentials
     * 
     * @param email The PayPal account email
     * @param password The account password
     */
    public FactoryPayPal(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    @Override
    public Pagamento createPayment() {
        if (email != null && password != null) {
            return new PagamentoPayPal(email, password);
        }
        return new PagamentoPayPal();
    }
    
    @Override
    protected String getFactoryName() {
        return "PayPal Pagamento Factory";
    }
    
    @Override
    public boolean isConfigured() {
        // Check if email is in valid format
        if (email == null) {
            return true; // Will use default
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
}