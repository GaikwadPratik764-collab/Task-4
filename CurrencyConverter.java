import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Mock Service to simulate fetching exchange rates from an API
class ExchangeRateService {
    // Hardcoded mock rates relative to USD (USD=1)
    private static final Map<String, Double> rates = new HashMap<>();

    static {
        // Example Rates (as of a hypothetical date)
        rates.put("USD", 1.0);
        rates.put("EUR", 0.85); // 1 USD = 0.85 EUR
        rates.put("GBP", 0.79); // 1 USD = 0.79 GBP
        rates.put("JPY", 150.0); // 1 USD = 150 JPY
        rates.put("INR", 88.76); // 1 USD = 88.76 INR
    }

    // Fetches the exchange rate from baseCurrency to targetCurrency
    public double getRate(String baseCurrency, String targetCurrency) {
        String base = baseCurrency.toUpperCase();
        String target = targetCurrency.toUpperCase();
        
        if (!rates.containsKey(base) || !rates.containsKey(target)) {
            throw new IllegalArgumentException("Unsupported currency code.");
        }
        
        // Use USD as the intermediate base (common practice with APIs)
        double rateToBaseUSD = 1.0 / rates.get(base);       // How many USD is 1 unit of baseCurrency
        double rateFromUSDToTarget = rates.get(target);     // How many units of targetCurrency is 1 USD
        
        // Exchange Rate = (1/Rate_Base_to_USD) * Rate_USD_to_Target
        return rateToBaseUSD * rateFromUSDToTarget;
    }

    public static String getSupportedCurrencies() {
        return String.join(", ", rates.keySet());
    }
}


public class CurrencyConverter {
    private Scanner scanner;
    private ExchangeRateService rateService;

    public CurrencyConverter() {
        this.scanner = new Scanner(System.in);
        this.rateService = new ExchangeRateService();
    }

    public void run() {
        System.out.println("\n*** WELCOME TO CURRENCY CONVERTER ***");
        System.out.println("Supported Currencies: " + ExchangeRateService.getSupportedCurrencies());
        
        // 1. Currency Selection: Base Currency
        String baseCurrency = getCurrencyInput("Enter the Base Currency (e.g., USD, EUR): ");
        
        // 1. Currency Selection: Target Currency
        String targetCurrency = getCurrencyInput("Enter the Target Currency (e.g., GBP, JPY): ");
        
        // 2. Amount Input
        double amount = getAmountInput("Enter the Amount you want to convert: ");
        
        try {
            // 3. Currency Conversion (using mock API/Service)
            // 4. Display Result
            double exchangeRate = rateService.getRate(baseCurrency, targetCurrency);
            double convertedAmount = amount * exchangeRate;
            
            System.out.println("\n--- CONVERSION RESULT ---");
            System.out.printf("Base Currency: %s\n", baseCurrency.toUpperCase());
            System.out.printf("Target Currency: %s\n", targetCurrency.toUpperCase());
            System.out.printf("Exchange Rate (%s to %s): %.4f\n", 
                                baseCurrency.toUpperCase(), targetCurrency.toUpperCase(), exchangeRate);
            System.out.printf("%.2f %s converts to %.2f %s\n", 
                                amount, baseCurrency.toUpperCase(), convertedAmount, targetCurrency.toUpperCase());
                                
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
            System.out.println("Please check the currency codes and try again.");
        } catch (Exception e) {
            System.out.println("\nAn unexpected error occurred during conversion.");
        }
    }

    // Helper method to get and validate currency input
    private String getCurrencyInput(String prompt) {
        String currency = "";
        while (currency.isEmpty()) {
            System.out.print(prompt);
            currency = scanner.nextLine().trim().toUpperCase();
            if (currency.isEmpty() || currency.length() != 3) {
                System.out.println("Invalid input. Please enter a 3-letter currency code.");
                currency = "";
            }
        }
        return currency;
    }

    // Helper method to get and validate amount input
    private double getAmountInput(String prompt) {
        double amount = -1;
        while (amount <= 0) {
            System.out.print(prompt);
            try {
                amount = Double.parseDouble(scanner.nextLine());
                if (amount <= 0) {
                    System.out.println("Amount must be greater than zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
        return amount;
    }

    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();
        converter.run();
    }
}
