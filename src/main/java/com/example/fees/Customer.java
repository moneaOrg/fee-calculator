package com.example.fees;

public class Customer {

    // BASIC, PREMIUM or BUSINESS
    public String plan;
    // made earlier this month, not counting the current transaction
    public int domesticTransfersThisMonth;
    // made earlier this month, not counting the current transaction
    public int atmWithdrawalsThisMonth;

    public Customer(String plan, int domesticTransfersThisMonth, int atmWithdrawalsThisMonth) {
        this.plan = plan;
        this.domesticTransfersThisMonth = domesticTransfersThisMonth;
        this.atmWithdrawalsThisMonth = atmWithdrawalsThisMonth;
    }
}
