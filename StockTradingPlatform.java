import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Class representing a Stock
class Stock {
    String symbol;
    double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

// Class representing the User's Portfolio
class Portfolio {
    double balance;
    Map<String, Integer> holdings; // Symbol, Quantity

    public Portfolio(double initialBalance) {
        this.balance = initialBalance;
        this.holdings = new HashMap<>();
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;
        if (cost > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= cost;
            holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + quantity);
            System.out.println("Bought " + quantity + " shares of " + stock.symbol);
        }
    }

    public void sellStock(Stock stock, int quantity) {
        if (!holdings.containsKey(stock.symbol) || holdings.get(stock.symbol) < quantity) {
            System.out.println("Not enough shares to sell!");
        } else {
            double revenue = stock.price * quantity;
            balance += revenue;
            int currentQty = holdings.get(stock.symbol);
            if (currentQty == quantity) {
                holdings.remove(stock.symbol);
            } else {
                holdings.put(stock.symbol, currentQty - quantity);
            }
            System.out.println("Sold " + quantity + " shares of " + stock.symbol);
        }
    }

    public void printPortfolio(Map<String, Stock> market) {
        System.out.println("\n--- Current Portfolio ---");
        System.out.printf("Cash Balance: $%.2f%n", balance);
        System.out.println("Stocks Owned:");
        if (holdings.isEmpty()) System.out.println("  (None)");
        
        double totalValue = balance;
        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            String symbol = entry.getKey();
            int qty = entry.getValue();
            double currentPrice = market.get(symbol).price;
            double value = qty * currentPrice;
            totalValue += value;
            System.out.printf("  %s: %d shares (Value: $%.2f)%n", symbol, qty, value);
        }
        System.out.printf("Total Portfolio Value: $%.2f%n", totalValue);
    }
}

// Main Main Class
public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Initialize Market Data
        Map<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("AAPL", 150.00));
        market.put("GOOGL", new Stock("GOOGL", 2800.00));
        market.put("TSLA", new Stock("TSLA", 700.00));

        // Initialize Portfolio with $10,000
        Portfolio myPortfolio = new Portfolio(10000.00);

        while (true) {
            System.out.println("\n--- Stock Market Menu ---");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. Check Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Market Data ---");
                    for (Stock s : market.values()) {
                        System.out.printf("%s: $%.2f%n", s.symbol, s.price);
                    }
                    break;
                case 2:
                    System.out.print("Enter Stock Symbol (e.g., AAPL): ");
                    String buySymbol = scanner.next().toUpperCase();
                    if (market.containsKey(buySymbol)) {
                        System.out.print("Enter Quantity: ");
                        int qty = scanner.nextInt();
                        myPortfolio.buyStock(market.get(buySymbol), qty);
                    } else {
                        System.out.println("Stock not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Stock Symbol to Sell: ");
                    String sellSymbol = scanner.next().toUpperCase();
                    if (market.containsKey(sellSymbol)) {
                        System.out.print("Enter Quantity: ");
                        int qty = scanner.nextInt();
                        myPortfolio.sellStock(market.get(sellSymbol), qty);
                    } else {
                        System.out.println("Stock not recognized.");
                    }
                    break;
                case 4:
                    myPortfolio.printPortfolio(market);
                    break;
                case 5:
                    System.out.println("Exiting platform...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}