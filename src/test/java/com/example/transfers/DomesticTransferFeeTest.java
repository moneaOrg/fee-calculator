package com.example.transfers;

import com.example.money.Money;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class DomesticTransferFeeTest {

    private static final LocalDate MARCH_10 = LocalDate.of(2026, 3, 10);
    private static final LocalDate MARCH_20 = LocalDate.of(2026, 3, 20);
    private static final LocalDate APRIL_1 = LocalDate.of(2026, 4, 1);

    private final InMemoryTransferRepository transfers = new InMemoryTransferRepository();
    private final DomesticTransferFee fee = new DomesticTransferFee(transfers);

    @Test
    void firstTransferOfTheMonthIsFree() {
        Money charged = fee.charge(transfer("alice", Plan.BASIC, MARCH_20));

        assertThat(charged).isEqualTo(Money.sek("0"));
    }

    @Test
    void transferCostsWhenTheFreeTransfersAreUsedUp() {
        recordEarlierTransfers(14, "alice", Plan.BASIC, MARCH_10);

        Money charged = fee.charge(transfer("alice", Plan.BASIC, MARCH_20));

        assertThat(charged).isEqualTo(Money.sek("2"));
    }

    @Test
    void premiumPaysLikeBasic() {
        recordEarlierTransfers(14, "alice", Plan.PREMIUM, MARCH_10);

        Money charged = fee.charge(transfer("alice", Plan.PREMIUM, MARCH_20));

        assertThat(charged).isEqualTo(Money.sek("2"));
    }

    @Test
    void transfersAreAlwaysFreeForBusiness() {
        recordEarlierTransfers(14, "alice", Plan.BUSINESS, MARCH_10);

        Money charged = fee.charge(transfer("alice", Plan.BUSINESS, MARCH_20));

        assertThat(charged).isEqualTo(Money.sek("0"));
    }

    @Test
    void freeTransfersStartOverEachMonth() {
        recordEarlierTransfers(14, "alice", Plan.BASIC, MARCH_20);

        Money charged = fee.charge(transfer("alice", Plan.BASIC, APRIL_1));

        assertThat(charged).isEqualTo(Money.sek("0"));
    }

    @Test
    void freeTransfersAreCountedPerCustomer() {
        recordEarlierTransfers(14, "bob", Plan.BASIC, MARCH_10);

        Money charged = fee.charge(transfer("alice", Plan.BASIC, MARCH_20));

        assertThat(charged).isEqualTo(Money.sek("0"));
    }

    private void recordEarlierTransfers(int count, String customerId, Plan plan, LocalDate date) {
        for (int i = 0; i < count; i++) {
            transfers.add(transfer(customerId, plan, date));
        }
    }

    private static DomesticTransfer transfer(String customerId, Plan plan, LocalDate date) {
        return new DomesticTransfer(customerId, plan, date, Money.sek("500"));
    }
}
