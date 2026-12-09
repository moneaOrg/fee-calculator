package com.example.fees;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class FeeCalculator {

    public double calculate(Transaction t, Customer c) {
        double fee = 0;
        if (t.type.equals("DOMESTIC_TRANSFER")) {
            if (!c.plan.equals("BUSINESS")) {
                if (c.domesticTransfersThisMonth >= 10) {
                    fee = 2;
                }
            }
        } else if (t.type.equals("INTERNATIONAL_TRANSFER")) {
            double sek = t.amount * ExchangeRates.toSek(t.currency);
            fee = sek * 0.005;
            if (fee < 25) {
                fee = 25;
            }
            if (fee > 250) {
                fee = 250;
            }
            if (c.plan.equals("PREMIUM")) {
                fee = fee / 2;
            }
        } else if (t.type.equals("CARD_PAYMENT")) {
            if (!t.currency.equals("SEK")) {
                double sek = t.amount * ExchangeRates.toSek(t.currency);
                if (c.plan.equals("PREMIUM")) {
                    fee = 0;
                } else {
                    double markup = 0.015;
                    if (c.plan.equals("BASIC")) {
                        DayOfWeek day = LocalDate.now().getDayOfWeek();
                        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
                            markup = markup + 0.005;
                        }
                    }
                    fee = sek * markup;
                }
            }
        } else if (t.type.equals("ATM_WITHDRAWAL")) {
            if (c.plan.equals("BASIC")) {
                if (c.atmWithdrawalsThisMonth >= 2) {
                    fee = 5;
                }
            }
        } else {
            throw new IllegalArgumentException("Unknown transaction type: " + t.type);
        }
        return Math.round(fee * 100) / 100.0;
    }
}
