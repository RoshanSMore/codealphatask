package StockTradingSimulator;

import java.util.Map;
import java.util.HashMap;

public class Portfolio {

    private Map<String, Integer> holdings = new HashMap<>();
    private double balance;

    // ✅ Proper constructor (no void, matches class name)
    public Portfolio(double initialBalance) {
        this.balance = initialBalance;
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;
        if (cost > balance) {
            System.out.println("❌ Not enough balance!");
            return;
        }
        balance -= cost;
        holdings.put(stock.getSymbol(), holdings.getOrDefault(stock.getSymbol(), 0) + quantity);
        System.out.println("✅ Bought " + quantity + " of " + stock.getSymbol());
    }

    public void sellStock(Stock stock, int quantity) {
        int owned = holdings.getOrDefault(stock.getSymbol(), 0);
        if (owned < quantity) {
            System.out.println("❌ Not enough shares to sell!");
            return;
        }
        holdings.put(stock.getSymbol(), owned - quantity);
        balance += stock.getPrice() * quantity;
        System.out.println("✅ Sold " + quantity + " of " + stock.getSymbol());
    }

    public void displayPortfolio(Map<String, Stock> market) {
        System.out.println("\n===== Portfolio =====");
        System.out.println("Balance: $" + balance);
        double totalValue = balance;
        for (String symbol : holdings.keySet()) {
            int qty = holdings.get(symbol);
            double value = qty * market.get(symbol).getPrice();
            totalValue += value;
            System.out.println(symbol + " : " + qty + " shares, Value: $" + value);
        }
        System.out.println("Total Portfolio Value: $" + totalValue);
    }

    // Getters
    public double getBalance() {
        return balance;
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }
}
