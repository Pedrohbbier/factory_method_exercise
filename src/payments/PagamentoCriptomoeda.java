package src.payments;

import java.util.*;
import src.interfaces.Pagamento;

/**
 * Cryptocurrency Pagamento Implementation
 * Handles cryptocurrency payment processing with wallet validation
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class PagamentoCriptomoeda implements Pagamento {
    
    private String walletAddress;
    private String privateKey;
    private String cryptoType;
    private double walletBalance;
    private Map<String, Double> exchangeRates;
    private Map<String, Double> walletBalances;
    
    /**
     * Constructor for PagamentoCriptomoeda
     */
    public PagamentoCriptomoeda() {
        this.walletAddress = "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa";
        this.privateKey = "asdihasuhduhdciuh";
        this.cryptoType = "Bitcoin";
        this.walletBalance = 0.5; // BTC
        initializeExchangeRates();
        initializeWallets();
    }
    
    /**
     * Constructor with parameters
     * 
     * @param walletAddress The cryptocurrency wallet address
     * @param privateKey The wallet private key
     * @param cryptoType The type of cryptocurrency
     */
    public PagamentoCriptomoeda(String walletAddress, String privateKey, String cryptoType) {
        this.walletAddress = walletAddress;
        this.privateKey = privateKey;
        this.cryptoType = cryptoType;
        this.walletBalance = 0.5; // Default balance
        initializeExchangeRates();
        initializeWallets();
    }
    
    /**
     * Initializes exchange rates for different cryptocurrencies
     */
    private void initializeExchangeRates() {
        exchangeRates = new HashMap<>();
        exchangeRates.put("Bitcoin", 43500.00);  // 1 BTC = $43,500
        exchangeRates.put("Ethereum", 2250.00);   // 1 ETH = $2,250
        exchangeRates.put("Litecoin", 65.00);     // 1 LTC = $65
        exchangeRates.put("Ripple", 0.55);        // 1 XRP = $0.55
    }
    
    /**
     * Initializes mock wallet balances
     */
    private void initializeWallets() {
        walletBalances = new HashMap<>();
        walletBalances.put("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", 0.5);      // BTC
        walletBalances.put("0x742d35Cc6634C0532925a3b844Bc9e7595f0bEb7", 10.0); // ETH
        walletBalances.put("LVg2kJoFNg45Nbpy53h7Fe1wKyeXVRhMH9", 100.0);     // LTC
        walletBalances.put("rN7n7otQDd6FczFgLdSqtcsAUxDkw6fzRH", 5000.0);    // XRP
    }
    
    @Override
    public String processarPagamento(double amount) {
        System.out.println("=== CRYPTOCURRENCY PAYMENT PROCESSING ===");
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("Cryptocurrency: " + cryptoType);
        System.out.println("Wallet Address: " + maskWalletAddress(walletAddress));
        
        if (!validatePayment(amount)) {
            return "ERROR: Cryptocurrency payment failed - Insufficient balance or invalid wallet";
        }
        
        // Calculate crypto amount
        double exchangeRate = exchangeRates.getOrDefault(cryptoType, 1.0);
        double cryptoAmount = amount / exchangeRate;
        
        System.out.println("Exchange Rate: 1 " + cryptoType + " = $" + String.format("%.2f", exchangeRate));
        System.out.println("Crypto Amount: " + String.format("%.8f", cryptoAmount) + " " + cryptoType);
        
        // Simulate blockchain transaction
        System.out.println("Initiating blockchain transaction...");
        System.out.println("Broadcasting to network...");
        System.out.println("Waiting for confirmations...");
        
        // Simulate mining fee
        double miningFee = cryptoAmount * 0.0001; // 0.01% mining fee
        double totalCrypto = cryptoAmount + miningFee;
        
        // Update wallet balance
        double currentBalance = walletBalances.get(walletAddress);
        walletBalances.put(walletAddress, currentBalance - totalCrypto);
        
        // Generate transaction hash
        String transactionHash = generateTransactionHash();
        
        System.out.println("✓ Transaction confirmed on blockchain!");
        System.out.println("Mining Fee: " + String.format("%.8f", miningFee) + " " + cryptoType);
        System.out.println("Remaining Balance: " + String.format("%.8f", walletBalances.get(walletAddress)) + " " + cryptoType);
        
        return "SUCCESS: Cryptocurrency payment of $" + String.format("%.2f", amount) + 
               " (" + String.format("%.8f", cryptoAmount) + " " + cryptoType + ") processed successfully. " +
               "Transaction Hash: " + transactionHash + 
               ". Remaining balance: " + String.format("%.8f", walletBalances.get(walletAddress)) + " " + cryptoType;
    }
    
    @Override
    public boolean validatePayment(double amount) {
        // Validate wallet address format
        if (!isValidWalletAddress(walletAddress)) {
            System.out.println("Validation Error: Invalid wallet address format");
            return false;
        }
        
        // Check if wallet exists
        if (!walletBalances.containsKey(walletAddress)) {
            System.out.println("Validation Error: Wallet not found in the network");
            return false;
        }
        
        // Get exchange rate
        double exchangeRate = exchangeRates.getOrDefault(cryptoType, 0.0);
        if (exchangeRate == 0.0) {
            System.out.println("Validation Error: Unsupported cryptocurrency");
            return false;
        }
        
        // Calculate required crypto amount (including mining fee)
        double cryptoAmount = amount / exchangeRate;
        double miningFee = cryptoAmount * 0.0001; // 0.01% mining fee
        double totalRequired = cryptoAmount + miningFee;
        
        // Check wallet balance
        double balance = walletBalances.get(walletAddress);
        if (totalRequired > balance) {
            System.out.println("Validation Error: Insufficient cryptocurrency balance");
            System.out.println("Required: " + String.format("%.8f", totalRequired) + " " + cryptoType);
            System.out.println("Available: " + String.format("%.8f", balance) + " " + cryptoType);
            return false;
        }
        
        if (amount <= 0) {
            System.out.println("Validation Error: Invalid amount");
            return false;
        }
        
        // Simulate network connectivity check
        System.out.println("✓ Connected to blockchain network");
        System.out.println("✓ Wallet signature verified");
        System.out.println("✓ Sufficient balance confirmed");
        
        return true;
    }
    
    /**
     * Validates wallet address format
     * 
     * @param address The wallet address to validate
     * @return boolean indicating if the address format is valid
     */
    private boolean isValidWalletAddress(String address) {
        if (address == null || address.isEmpty()) {
            return false;
        }
        
        // Simplified validation - check length and characters
        if (cryptoType.equals("Bitcoin")) {
            return address.matches("^[13][a-km-zA-HJ-NP-Z1-9]{25,34}$");
        } else if (cryptoType.equals("Ethereum")) {
            return address.matches("^0x[a-fA-F0-9]{40}$");
        }
        
        // Default validation for other cryptocurrencies
        return address.length() >= 26 && address.length() <= 42;
    }
    
    /**
     * Masks the wallet address for security
     * 
     * @param address The wallet address to mask
     * @return String containing the masked address
     */
    private String maskWalletAddress(String address) {
        if (address.length() <= 10) {
            return address;
        }
        return address.substring(0, 6) + "..." + address.substring(address.length() - 4);
    }
    
    /**
     * Generates a transaction hash
     * 
     * @return String containing the transaction hash
     */
    private String generateTransactionHash() {
        String chars = "0123456789abcdef";
        StringBuilder hash = new StringBuilder("0x");
        Random random = new Random();
        
        for (int i = 0; i < 64; i++) {
            hash.append(chars.charAt(random.nextInt(chars.length())));
        }
        
        return hash.toString();
    }
    
    @Override
    public String getPaymentType() {
        return "Cryptocurrency (" + cryptoType + ")";
    }
    
    /**
     * Gets the current wallet balance
     * 
     * @return The current wallet balance in cryptocurrency
     */
    public double getWalletBalance() {
        return walletBalances.getOrDefault(walletAddress, 0.0);
    }
}