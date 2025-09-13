package StockTradingSimulator;

import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class TradingSimulator {

    static Map<String, Stock> market = new HashMap<>();
    static Portfolio portfolio;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Load market stocks
        market.put("AAPL", new Stock("AAPL", 150.0));
        market.put("GOOG", new Stock("GOOG", 2800.0));
        market.put("TSLA", new Stock("TSLA", 700.0));
        market.put("AMZN", new Stock("AMZN", 3300.0));

        portfolio = new Portfolio(10000.0); // initial balance

        while (true) {
            System.out.println("\n===== Stock Trading Simulator =====");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayMarket();
                    break;
                case 2:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.nextLine().toUpperCase();
                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();
                    if (market.containsKey(buySymbol)) {
                        portfolio.buyStock(market.get(buySymbol), buyQty);
                    } else {
                        System.out.println("❌ Stock not found.");
                    }
                    break;
                case 3:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.nextLine().toUpperCase();
                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();
                    if (market.containsKey(sellSymbol)) {
                        portfolio.sellStock(market.get(sellSymbol), sellQty);
                    } else {
                        System.out.println("❌ Stock not found.");
                    }
                    break;
                case 4:
                    portfolio.displayPortfolio(market);
                    break;
                case 5:
                    System.out.println("👋 Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("❌ Invalid option!");
            }
        }
    }

    static void displayMarket() {
        System.out.println("\n===== Market Data =====");
        for (Stock s : market.values()) {
            System.out.println(s.getSymbol() + " : $" + s.getPrice());
        }
    }
}
