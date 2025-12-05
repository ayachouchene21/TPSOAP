package org.example.service;

import org.example.model.Account;
import org.example.model.Transaction;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.*;

@WebService
public class ECommerceService{

    private static final Map<String, Account> accounts = new HashMap<>();

    static {
        // mock data
        accounts.put("ACC1", new Account("ACC1", "Aya", 1500));
        accounts.put("ACC2", new Account("ACC2", "Samer", 800));
    }

    @WebMethod
    public Account getAccount(@WebParam(name="accountId") String accountId) {
        return accounts.get(accountId);
    }

    @WebMethod
    public double getBalance(@WebParam(name="accountId") String accountId) {
        Account acc = accounts.get(accountId);
        return acc != null ? acc.getBalance() : -1;
    }

    @WebMethod
    public String pay(@WebParam(name="accountId") String accountId, @WebParam(name="amount") double amount) {
        Account acc = accounts.get(accountId);

        if (acc == null) return "Compte introuvable";

        if (acc.getBalance() < amount)
            return "Solde insuffisant";

        acc.setBalance(acc.getBalance() - amount);
        acc.addTransaction(new Transaction(
                UUID.randomUUID().toString(),
                amount,
                "PAYMENT",
                new Date()
        ));

        return "Paiement effectué avec succès";
    }

    @WebMethod
    public List<Transaction> getTransactions(@WebParam(name="accountId") String accountId) {
        Account acc = accounts.get(accountId);
        return acc != null ? acc.getTransactions() : new ArrayList<>();
    }

    @WebMethod
    public List<Transaction> getAllTransactions() {
        List<Transaction> all = new ArrayList<>();
        for (Account acc : accounts.values()) {
            all.addAll(acc.getTransactions());
        }
        return all;
    }

}

