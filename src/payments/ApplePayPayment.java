package src.payments;

import java.util.*;
import src.interfaces.Pagamento;


/**
 * Apple Pay Pagamento Implementation (Extension)
 * Handles Apple Pay payment processing with device and biometric validation
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class ApplePayPayment implements Pagamento {
    
    private String deviceId;
    private String appleId;
    private String touchIdToken;
    private boolean isBiometricEnabled;
    private Map<String, List<String>> linkedCards;
    private Map<String, Double> deviceLimits;
    
    /**
     * Constructor for ApplePayPayment
     */
    public ApplePayPayment() {
        this.deviceId = "iPhone-14-Pro-A1B2C3D4";
        this.appleId = "user@icloud.com";
        this.touchIdToken = generateBiometricToken();
        this.isBiometricEnabled = true;
        initializeApplePayData();
    }
    
    /**
     * Constructor with parameters
     * 
     * @param deviceId The Apple device identifier
     * @param appleId The Apple ID email
     * @param isBiometricEnabled Whether biometric authentication is enabled
     */
    public ApplePayPayment(String deviceId, String appleId, boolean isBiometricEnabled) {
        this.deviceId = deviceId;
        this.appleId = appleId;
        this.touchIdToken = generateBiometricToken();
        this.isBiometricEnabled = isBiometricEnabled;
        initializeApplePayData();
    }
    
    /**
     * Initializes Apple Pay mock data
     */
    private void initializeApplePayData() {
        linkedCards = new HashMap<>();
        deviceLimits = new HashMap<>();
        
        // Simulate linked cards for Apple IDs
        linkedCards.put("user@icloud.com", Arrays.asList(
            "**** 1234 (Visa)",
            "**** 5678 (Mastercard)",
            "**** 9012 (American Express)"
        ));
        linkedCards.put("john@icloud.com", Arrays.asList(
            "**** 4567 (Visa)",
            "**** 8901 (Discover)"
        ));
        
        // Simulate daily transaction limits per device
        deviceLimits.put("iPhone-14-Pro-A1B2C3D4", 5000.00);
        deviceLimits.put("iPhone-13-B2C3D4E5", 3000.00);
        deviceLimits.put("Apple-Watch-Series8-C3D4E5F6", 1000.00);
        deviceLimits.put("iPad-Pro-M2-D4E5F6G7", 2000.00);
    }
    
    @Override
    public String processarPagamento(double amount) {
        System.out.println("=== APPLE PAY PAYMENT PROCESSING ===");
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("Device: " + maskDeviceId(deviceId));
        System.out.println("Apple ID: " + maskEmail(appleId));
        
        if (!validatePayment(amount)) {
            return "ERROR: Apple Pay payment failed - Authentication error or limit exceeded";
        }
        
        // Simulate payment processing
        System.out.println("Authenticating with Face ID / Touch ID...");
        simulateBiometricAuth();
        
        System.out.println("Generating secure payment token...");
        String paymentToken = generateSecurePaymentToken();
        
        System.out.println("Selecting default payment card...");
        List<String> cards = linkedCards.get(appleId);
        String selectedCard = cards != null && !cards.isEmpty() ? cards.get(0) : "Default Card";
        System.out.println("Using: " + selectedCard);
        
        System.out.println("Processing through Apple Pay network...");
        System.out.println("Applying tokenization for security...");
        
        // Generate transaction ID
        String transactionId = generateTransactionId();
        
        // Update daily limit
        double currentLimit = deviceLimits.get(deviceId);
        deviceLimits.put(deviceId, currentLimit - amount);
        
        System.out.println("✓ Pagamento authorized by Apple Pay!");
        System.out.println("Daily limit remaining: $" + String.format("%.2f", deviceLimits.get(deviceId)));
        
        return "SUCCESS: Apple Pay payment of $" + String.format("%.2f", amount) + 
               " processed successfully. Transaction ID: " + transactionId + 
               ". Device: " + maskDeviceId(deviceId) + 
               ". Card: " + selectedCard +
               ". Daily limit remaining: $" + String.format("%.2f", deviceLimits.get(deviceId));
    }
    
    @Override
    public boolean validatePayment(double amount) {
        // Validate device ID
        if (!isValidDevice(deviceId)) {
            System.out.println("Validation Error: Unrecognized or unauthorized device");
            return false;
        }
        
        // Validate Apple ID
        if (!isValidAppleId(appleId)) {
            System.out.println("Validation Error: Invalid Apple ID format");
            return false;
        }
        
        // Check if Apple Pay is set up
        if (!isApplePaySetup()) {
            System.out.println("Validation Error: Apple Pay is not configured on this device");
            return false;
        }
        
        // Check linked cards
        List<String> cards = linkedCards.get(appleId);
        if (cards == null || cards.isEmpty()) {
            System.out.println("Validation Error: No payment cards linked to Apple Pay");
            return false;
        }
        
        // Check biometric authentication
        if (isBiometricEnabled && !verifyBiometric()) {
            System.out.println("Validation Error: Biometric authentication failed");
            return false;
        }
        
        // Check daily transaction limit
        double dailyLimit = deviceLimits.getOrDefault(deviceId, 0.0);
        if (amount > dailyLimit) {
            System.out.println("Validation Error: Transaction exceeds daily Apple Pay limit");
            System.out.println("Daily limit remaining: $" + String.format("%.2f", dailyLimit));
            return false;
        }
        
        if (amount <= 0) {
            System.out.println("Validation Error: Invalid amount");
            return false;
        }
        
        System.out.println("✓ Device authenticated");
        System.out.println("✓ Apple ID verified");
        System.out.println("✓ " + cards.size() + " payment card(s) available");
        System.out.println("✓ Biometric authentication " + (isBiometricEnabled ? "completed" : "bypassed"));
        
        return true;
    }
    
    /**
     * Validates device ID format and authorization
     * 
     * @param deviceId The device ID to validate
     * @return boolean indicating if the device is valid
     */
    private boolean isValidDevice(String deviceId) {
        if (deviceId == null || deviceId.isEmpty()) {
            return false;
        }
        
        // Check if device is registered
        return deviceLimits.containsKey(deviceId);
    }
    
    /**
     * Validates Apple ID email format
     * 
     * @param appleId The Apple ID to validate
     * @return boolean indicating if the Apple ID is valid
     */
    private boolean isValidAppleId(String appleId) {
        if (appleId == null || appleId.isEmpty()) {
            return false;
        }
        
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return appleId.matches(emailRegex) && linkedCards.containsKey(appleId);
    }
    
    /**
     * Checks if Apple Pay is configured on the device
     * 
     * @return boolean indicating if Apple Pay is set up
     */
    private boolean isApplePaySetup() {
        // Simulate checking Apple Pay setup
        return deviceLimits.containsKey(deviceId) && linkedCards.containsKey(appleId);
    }
    
    /**
     * Verifies biometric authentication
     * 
     * @return boolean indicating if biometric verification passed
     */
    private boolean verifyBiometric() {
        // Simulate biometric verification
        return touchIdToken != null && !touchIdToken.isEmpty();
    }
    
    /**
     * Simulates biometric authentication process
     */
    private void simulateBiometricAuth() {
        if (isBiometricEnabled) {
            System.out.println("→ Face ID scan initiated...");
            try {
                Thread.sleep(500); // Simulate scan time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("✓ Biometric authentication successful");
        } else {
            System.out.println("→ Using passcode authentication...");
            System.out.println("✓ Passcode verified");
        }
    }
    
    /**
     * Generates a biometric token
     * 
     * @return String containing the biometric token
     */
    private String generateBiometricToken() {
        return "BIO-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    /**
     * Generates a secure payment token for Apple Pay
     * 
     * @return String containing the payment token
     */
    private String generateSecurePaymentToken() {
        return "APT-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }
    
    /**
     * Masks the device ID for security
     * 
     * @param deviceId The device ID to mask
     * @return String containing the masked device ID
     */
    private String maskDeviceId(String deviceId) {
        if (deviceId == null || deviceId.length() <= 10) {
            return deviceId;
        }
        
        String[] parts = deviceId.split("-");
        if (parts.length > 2) {
            return parts[0] + "-" + parts[1] + "-****";
        }
        return deviceId.substring(0, 6) + "****";
    }
    
    /**
     * Masks the email address for privacy
     * 
     * @param email The email to mask
     * @return String containing the masked email
     */
    private String maskEmail(String email) {
        if (email == null || !email.contains("@")) {
            return email;
        }
        
        String[] parts = email.split("@");
        String username = parts[0];
        String domain = parts[1];
        
        if (username.length() > 2) {
            username = username.substring(0, 2) + "***";
        }
        
        return username + "@" + domain;
    }
    
    /**
     * Generates a unique transaction ID
     * 
     * @return String containing the transaction ID
     */
    private String generateTransactionId() {
        return "AP-" + System.currentTimeMillis() + "-" + new Random().nextInt(9999);
    }
    
    @Override
    public String getPaymentType() {
        return "Apple Pay";
    }
    
    /**
     * Gets the remaining daily limit
     * 
     * @return The remaining daily transaction limit
     */
    public double getRemainingDailyLimit() {
        return deviceLimits.getOrDefault(deviceId, 0.0);
    }
}