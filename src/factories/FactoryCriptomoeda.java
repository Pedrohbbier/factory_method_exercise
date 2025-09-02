package src.factories;
import src.interfaces.Pagamento;
import src.payments.*;

/**
 * Cryptocurrency Pagamento Factory
 * Concrete factory for creating Cryptocurrency payment instances
 * 
 * @author Pagamento System
 * @version 1.0
 */
public class FactoryCriptomoeda extends PaymentFactory {
    
    private String walletAddress;
    private String privateKey;
    private String cryptoType;
    
    /**
     * Default constructor
     */
    public FactoryCriptomoeda() {
        this.cryptoType = "Bitcoin"; // Default cryptocurrency
    }
    
    /**
     * Constructor with wallet details
     * 
     * @param walletAddress The cryptocurrency wallet address
     * @param privateKey The wallet private key
     * @param cryptoType The type of cryptocurrency
     */
    public FactoryCriptomoeda(String walletAddress, String privateKey, String cryptoType) {
        this.walletAddress = walletAddress;
        this.privateKey = privateKey;
        this.cryptoType = cryptoType;
    }
    
    @Override
    public Pagamento createPayment() {
        if (walletAddress != null && privateKey != null && cryptoType != null) {
            return new PagamentoCriptomoeda(walletAddress, privateKey, cryptoType);
        }
        return new PagamentoCriptomoeda();
    }
    
    @Override
    protected String getFactoryName() {
        return "Cryptocurrency Pagamento Factory (" + 
               (cryptoType != null ? cryptoType : "Bitcoin") + ")";
    }
    
    @Override
    public boolean isConfigured() {
        // Basic validation for wallet configuration
        return walletAddress == null || (walletAddress != null && walletAddress.length() >= 26);
    }
}
