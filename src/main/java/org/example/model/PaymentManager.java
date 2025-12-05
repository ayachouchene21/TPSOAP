package org.example.model;

import java.util.*;

public class PaymentManager {

    private Map<String, Transaction> transactions = new HashMap<>();

    // Process a payment
    public String processPayment(String accountId, double amount) {
        if (amount <= 0) {
            return null;
        }

        String id = UUID.randomUUID().toString();
        Transaction t = new Transaction(id, amount, "PAYMENT", new Date());
        transactions.put(id, t);
        return id;
    }

    // Find a transaction
    public Transaction getTransaction(String id) {
        return transactions.get(id);
    }

    // All user transactions (mock)
    public List<Transaction> getUserTransactions(String userId) {
        return new ArrayList<>(transactions.values());
    }

    // Exchange rates simulation
    public double getRate(String from, String to) {
        Map<String, Double> rates = Map.of(
                "USD_EUR", 0.92,
                "EUR_USD", 1.08,
                "USD_TND", 3.15,
                "TND_USD", 0.32,
                "EUR_TND", 3.40,
                "TND_EUR", 0.29
        );

        return rates.getOrDefault(from + "_" + to, 1.0);
    }
}
