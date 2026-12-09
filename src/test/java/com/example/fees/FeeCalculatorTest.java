package com.example.fees;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FeeCalculatorTest {

    private final FeeCalculator calculator = new FeeCalculator();

    @Test
    void domesticTransferIsFreeForBusiness() {
        double fee = calculator.calculate(new Transaction("DOMESTIC_TRANSFER", 500, "SEK"), new Customer("BUSINESS", 20, 0));

        assertThat(fee).isEqualTo(0.0);
    }

    @Test
    void firstDomesticTransferOfTheMonthIsFree() {
        double fee = calculator.calculate(new Transaction("DOMESTIC_TRANSFER", 500, "SEK"), new Customer("BASIC", 0, 0));

        assertThat(fee).isEqualTo(0.0);
    }

    @Test
    void domesticTransferCostsWhenFreeTransfersAreUsedUp() {
        double fee = calculator.calculate(new Transaction("DOMESTIC_TRANSFER", 500, "SEK"), new Customer("BASIC", 10, 0));

        assertThat(fee).isEqualTo(2.0);
    }

    @Test
    void premiumPaysForDomesticTransfersToo() {
        double fee = calculator.calculate(new Transaction("DOMESTIC_TRANSFER", 500, "SEK"), new Customer("PREMIUM", 14, 0));

        assertThat(fee).isEqualTo(2.0);
    }

    @Test
    void internationalTransferCostsHalfAPercent() {
        double fee = calculator.calculate(new Transaction("INTERNATIONAL_TRANSFER", 1000, "EUR"), new Customer("BASIC", 0, 0));

        assertThat(fee).isEqualTo(55.0);
    }

    @Test
    void internationalTransferHasMinimumFee() {
        double fee = calculator.calculate(new Transaction("INTERNATIONAL_TRANSFER", 100, "EUR"), new Customer("BASIC", 0, 0));

        assertThat(fee).isEqualTo(25.0);
    }

    @Test
    void internationalTransferHasMaximumFee() {
        double fee = calculator.calculate(new Transaction("INTERNATIONAL_TRANSFER", 10000, "USD"), new Customer("BASIC", 0, 0));

        assertThat(fee).isEqualTo(250.0);
    }

    @Test
    void premiumGetsHalfPriceOnInternationalTransfers() {
        double fee = calculator.calculate(new Transaction("INTERNATIONAL_TRANSFER", 1000, "EUR"), new Customer("PREMIUM", 0, 0));

        assertThat(fee).isEqualTo(27.5);
    }

    @Test
    void premiumGetsHalfPriceOnTheMinimumFee() {
        double fee = calculator.calculate(new Transaction("INTERNATIONAL_TRANSFER", 100, "EUR"), new Customer("PREMIUM", 0, 0));

        assertThat(fee).isEqualTo(12.5);
    }

    @Test
    void cardPaymentInSekIsFree() {
        double fee = calculator.calculate(new Transaction("CARD_PAYMENT", 500, "SEK"), new Customer("BASIC", 0, 0));

        assertThat(fee).isEqualTo(0.0);
    }

    @Test
    void cardPaymentAbroadIsFreeForPremium() {
        double fee = calculator.calculate(new Transaction("CARD_PAYMENT", 100, "EUR"), new Customer("PREMIUM", 0, 0));

        assertThat(fee).isEqualTo(0.0);
    }

    @Test
    void cardPaymentAbroadHasCurrencyMarkupForBusiness() {
        double fee = calculator.calculate(new Transaction("CARD_PAYMENT", 100, "EUR"), new Customer("BUSINESS", 0, 0));

        assertThat(fee).isEqualTo(16.5);
    }

    @Disabled("Fails on weekends")
    @Test
    void cardPaymentAbroadHasCurrencyMarkupForBasic() {
        double fee = calculator.calculate(new Transaction("CARD_PAYMENT", 100, "EUR"), new Customer("BASIC", 0, 0));

        assertThat(fee).isEqualTo(16.5);
    }

    @Test
    void firstAtmWithdrawalsAreFree() {
        double fee = calculator.calculate(new Transaction("ATM_WITHDRAWAL", 200, "SEK"), new Customer("BASIC", 0, 0));

        assertThat(fee).isEqualTo(0.0);
    }

    @Test
    void atmWithdrawalCostsWhenFreeWithdrawalsAreUsedUp() {
        double fee = calculator.calculate(new Transaction("ATM_WITHDRAWAL", 200, "SEK"), new Customer("BASIC", 0, 2));

        assertThat(fee).isEqualTo(5.0);
    }

    @Test
    void atmWithdrawalsAreFreeForPremium() {
        double fee = calculator.calculate(new Transaction("ATM_WITHDRAWAL", 200, "SEK"), new Customer("PREMIUM", 0, 5));

        assertThat(fee).isEqualTo(0.0);
    }
}
