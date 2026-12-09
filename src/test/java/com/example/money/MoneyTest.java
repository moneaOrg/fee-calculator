package com.example.money;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @Test
    void isRoundedToTheSmallestUnitOfTheCurrency() {
        assertThat(Money.sek("10.125")).isEqualTo(Money.sek("10.12"));
        assertThat(Money.sek("10.135")).isEqualTo(Money.sek("10.14"));
    }

    @Test
    void isEqualRegardlessOfHowManyDecimalsItWasCreatedWith() {
        assertThat(Money.sek("10")).isEqualTo(Money.sek("10.00"));
    }

    @Test
    void addsAmountsInTheSameCurrency() {
        assertThat(Money.sek("10.50").plus(Money.sek("2.25"))).isEqualTo(Money.sek("12.75"));
    }

    @Test
    void subtractsAmountsInTheSameCurrency() {
        assertThat(Money.sek("10.50").minus(Money.sek("12.00"))).isEqualTo(Money.sek("-1.50"));
    }

    @Test
    void cannotCombineDifferentCurrencies() {
        assertThatThrownBy(() -> Money.sek("10").plus(Money.of("10", "EUR")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void comparesAmountsInTheSameCurrency() {
        assertThat(Money.sek("10.01").isGreaterThan(Money.sek("10.00"))).isTrue();
        assertThat(Money.sek("10.00").isGreaterThan(Money.sek("10.00"))).isFalse();
    }

    @Test
    void zeroInAGivenCurrency() {
        assertThat(Money.zero(Money.SEK)).isEqualTo(Money.sek("0"));
    }

    @Test
    void printsAmountAndCurrency() {
        assertThat(Money.sek("1234.5")).hasToString("1234.50 SEK");
    }
}
