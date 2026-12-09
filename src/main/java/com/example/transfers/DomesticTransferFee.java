package com.example.transfers;

import com.example.money.Money;

import java.time.YearMonth;

public final class DomesticTransferFee {

    private static final int FREE_TRANSFERS_PER_MONTH = 10;
    private static final Money FEE = Money.sek("2");

    private final TransferLog log;

    public DomesticTransferFee(TransferLog log) {
        this.log = log;
    }

    public Money charge(DomesticTransfer transfer) {
        log.record(transfer);
        return isFree(transfer) ? Money.zero(Money.SEK) : FEE;
    }

    private boolean isFree(DomesticTransfer transfer) {
        return transfer.plan() == Plan.BUSINESS || hasFreeTransfersLeft(transfer);
    }

    private boolean hasFreeTransfersLeft(DomesticTransfer transfer) {
        int earlierThisMonth = log.countInMonth(transfer.customerId(), YearMonth.from(transfer.date()));
        return earlierThisMonth < FREE_TRANSFERS_PER_MONTH;
    }
}
