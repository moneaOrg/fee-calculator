package com.example.transfers;

import com.example.money.Money;

import java.time.LocalDate;

public record DomesticTransfer(String customerId, Plan plan, LocalDate date, Money amount) {
}
