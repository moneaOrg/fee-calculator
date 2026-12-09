package com.example.statement;

import com.example.money.Money;

import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;

public final class MonthlyStatement {

    private final YearMonth month;
    private final List<StatementLine> lines;

    private MonthlyStatement(YearMonth month, List<StatementLine> lines) {
        this.month = month;
        this.lines = List.copyOf(lines);
    }

    public static MonthlyStatement of(YearMonth month, List<ChargedFee> fees) {
        List<StatementLine> lines = fees.stream()
                .filter(fee -> YearMonth.from(fee.date()).equals(month))
                .sorted(Comparator.comparing(ChargedFee::date))
                .map(fee -> new StatementLine(fee.date(), fee.description(), fee.amount()))
                .toList();
        return new MonthlyStatement(month, lines);
    }

    public YearMonth month() {
        return month;
    }

    public List<StatementLine> lines() {
        return lines;
    }

    public Money total() {
        return lines.stream()
                .map(StatementLine::amount)
                .reduce(Money.zero(Money.SEK), Money::plus);
    }
}
