package com.example.money;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MoneyTest {

    @Test
    void isRoundedToWholeOre() {
        assertThat(Money.sek("10.125")).isEqualTo(Money.sek("10.12"));
        assertThat(Money.sek("10.135")).isEqualTo(Money.sek("10.14"));
    }

    @Test
    void isEqualRegardlessOfHowManyDecimalsItWasCreatedWith() {
        assertThat(Money.sek("10")).isEqualTo(Money.sek("10.00"));
    }

    @Test
    void addsAmounts() {
        assertThat(Money.sek("10.50").plus(Money.sek("2.25"))).isEqualTo(Money.sek("12.75"));
    }

    @Test
    void subtractsAmounts() {
        assertThat(Money.sek("10.50").minus(Money.sek("12.00"))).isEqualTo(Money.sek("-1.50"));
    }

    @Test
    void comparesAmounts() {
        assertThat(Money.sek("10.01").isGreaterThan(Money.sek("10.00"))).isTrue();
        assertThat(Money.sek("10.00").isGreaterThan(Money.sek("10.00"))).isFalse();
    }

    @Test
    void zero() {
        assertThat(Money.zero()).isEqualTo(Money.sek("0"));
    }

    @Test
    void printsAmountInSek() {
        assertThat(Money.sek("1234.5")).hasToString("1234.50 SEK");
    }
}
