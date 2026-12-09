package com.example.statement;

import com.example.money.Money;

import java.time.LocalDate;

public record ChargedFee(LocalDate date, String description, Money amount) {
}
