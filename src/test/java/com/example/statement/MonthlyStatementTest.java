package com.example.statement;

import com.example.money.Money;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class MonthlyStatementTest {

    private static final YearMonth MARCH = YearMonth.of(2026, 3);

    @Test
    void coversTheGivenMonth() {
        assertThat(MonthlyStatement.of(MARCH, List.of()).month()).isEqualTo(MARCH);
    }

    @Test
    void listsTheFeesChargedInTheMonthInDateOrder() {
        MonthlyStatement statement = MonthlyStatement.of(MARCH, List.of(
                new ChargedFee(LocalDate.of(2026, 3, 20), "ATM withdrawal", Money.sek("5")),
                new ChargedFee(LocalDate.of(2026, 3, 2), "International transfer", Money.sek("55"))));

        assertThat(statement.lines()).containsExactly(
                new StatementLine(LocalDate.of(2026, 3, 2), "International transfer", Money.sek("55")),
                new StatementLine(LocalDate.of(2026, 3, 20), "ATM withdrawal", Money.sek("5")));
    }

    @Test
    void leavesOutFeesChargedInOtherMonths() {
        MonthlyStatement statement = MonthlyStatement.of(MARCH, List.of(
                new ChargedFee(LocalDate.of(2026, 2, 28), "Domestic transfer", Money.sek("2")),
                new ChargedFee(LocalDate.of(2026, 3, 1), "Domestic transfer", Money.sek("2")),
                new ChargedFee(LocalDate.of(2026, 4, 1), "Domestic transfer", Money.sek("2"))));

        assertThat(statement.lines())
                .extracting(StatementLine::date)
                .containsExactly(LocalDate.of(2026, 3, 1));
    }

    @Test
    void totalIsTheSumOfAllLines() {
        MonthlyStatement statement = MonthlyStatement.of(MARCH, List.of(
                new ChargedFee(LocalDate.of(2026, 3, 2), "International transfer", Money.sek("55")),
                new ChargedFee(LocalDate.of(2026, 3, 9), "Card payment abroad", Money.sek("16.50")),
                new ChargedFee(LocalDate.of(2026, 3, 20), "ATM withdrawal", Money.sek("5"))));

        assertThat(statement.total()).isEqualTo(Money.sek("76.50"));
    }

    @Test
    void totalIsZeroWhenNoFeesWereCharged() {
        MonthlyStatement statement = MonthlyStatement.of(MARCH, List.of());

        assertThat(statement.lines()).isEmpty();
        assertThat(statement.total()).isEqualTo(Money.sek("0"));
    }
}
