import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("   Welcome to the Java Currency Converter ");
        System.out.println("=========================================");

        while (running) {
            System.out.println("\nSelect the base currency (The currency you HAVE):");
            System.out.println("1. USD (US Dollar)");
            System.out.println("2. EUR (Euro)");
            System.out.println("3. GBP (British Pound)");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");
            
            int choice = scanner.nextInt();
            
            if (choice == 4) {
                running = false;
                System.out.println("\nThank you for using Currency Converter. Goodbye!");
                break;
            }

            System.out.print("Enter the amount to convert: ");
            double amount = scanner.nextDouble();

            System.out.println("\nSelect the target currency (The currency you WANT):");
            System.out.println("1. USD");
            System.out.println("2. EUR");
            System.out.println("3. GBP");
            System.out.print("Enter choice (1-3): ");
            int targetChoice = scanner.nextInt();

            convertCurrency(choice, targetChoice, amount);
        }
        scanner.close();
    }

    public static void convertCurrency(int base, int target, double amount) {
        // Mock exchange rates (Base: USD)
        // 1 USD = 0.92 EUR
        // 1 USD = 0.79 GBP
        double amountInUSD = amount;

        // Step 1: Convert base currency to USD standard
        if (base == 2) { // EUR to USD
            amountInUSD = amount / 0.92;
        } else if (base == 3) { // GBP to USD
            amountInUSD = amount / 0.79;
        }

        // Step 2: Convert USD standard to target currency
        double finalAmount = amountInUSD;
        String currencySign = "";

        if (target == 1) {
            finalAmount = amountInUSD;
            currencySign = "USD";
        } else if (target == 2) {
            finalAmount = amountInUSD * 0.92;
            currencySign = "EUR";
        } else if (target == 3) {
            finalAmount = amountInUSD * 0.79;
            currencySign = "GBP";
        }

        System.out.printf("\nContentment Result: %.2f %s\n", finalAmount, currencySign);
        System.out.println("-----------------------------------------");
    }
}
