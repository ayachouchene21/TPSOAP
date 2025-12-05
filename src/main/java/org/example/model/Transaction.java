package org.example.model;

import java.util.Date;

public class Transaction {
    private String id;
    private double amount;
    private String type; // PAYMENT, REFUND
    private Date date;

    public Transaction() {}

    public Transaction(String id, double amount, String type, Date date) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.date = date;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}

