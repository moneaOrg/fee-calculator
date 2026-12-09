package com.example.fees;

public class Transaction {

    // DOMESTIC_TRANSFER, INTERNATIONAL_TRANSFER, CARD_PAYMENT or ATM_WITHDRAWAL
    public String type;
    public double amount;
    public String currency;

    public Transaction(String type, double amount, String currency) {
        this.type = type;
        this.amount = amount;
        this.currency = currency;
    }
}
