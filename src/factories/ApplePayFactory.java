package src.factories;
import src.interfaces.Pagamento;
import src.payments.*;

/**
 * Apple Pay Pagamento Factory (Extension)
 * Concrete factory for creating Apple Pay payment instances
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class ApplePayFactory extends PaymentFactory {
    
    private String deviceId;
    private String appleId;
    private boolean isBiometricEnabled;
    
    /**
     * Default constructor
     */
    public ApplePayFactory() {
        this.isBiometricEnabled = true; // Default to biometric enabled
    }
    
    /**
     * Constructor with Apple Pay details
     * 
     * @param deviceId The Apple device identifier
     * @param appleId The Apple ID email
     * @param isBiometricEnabled Whether biometric authentication is enabled
     */
    public ApplePayFactory(String deviceId, String appleId, boolean isBiometricEnabled) {
        this.deviceId = deviceId;
        this.appleId = appleId;
        this.isBiometricEnabled = isBiometricEnabled;
    }
    
    @Override
    public Pagamento createPayment() {
        if (deviceId != null && appleId != null) {
            return new ApplePayPayment(deviceId, appleId, isBiometricEnabled);
        }
        return new ApplePayPayment();
    }
    
    @Override
    protected String getFactoryName() {
        return "Apple Pay Pagamento Factory";
    }
    
    @Override
    public boolean isConfigured() {
        // Check if Apple ID is in valid email format
        if (appleId == null) {
            return true; // Will use default
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return appleId.matches(emailRegex);
    }
    
    /**
     * Checks if biometric authentication is enabled
     * 
     * @return boolean indicating if biometric is enabled
     */
    public boolean isBiometricEnabled() {
        return isBiometricEnabled;
    }
}
