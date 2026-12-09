package com.example.fees;

import java.util.Map;

public class ExchangeRates {

    // TODO fetch from the rate provider instead
    private static final Map<String, Double> RATES_TO_SEK = Map.of(
            "SEK", 1.0,
            "EUR", 11.0,
            "USD", 10.0,
            "GBP", 13.0,
            "NOK", 1.0,
            "DKK", 1.5);

    public static double toSek(String currency) {
        return RATES_TO_SEK.get(currency);
    }
}
