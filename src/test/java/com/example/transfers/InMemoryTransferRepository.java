package com.example.transfers;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

class InMemoryTransferRepository implements TransferRepository {

    private final List<DomesticTransfer> transfers = new ArrayList<>();

    @Override
    public void add(DomesticTransfer transfer) {
        transfers.add(transfer);
    }

    @Override
    public int countInMonth(String customerId, YearMonth month) {
        return (int) transfers.stream()
                .filter(transfer -> transfer.customerId().equals(customerId))
                .filter(transfer -> YearMonth.from(transfer.date()).equals(month))
                .count();
    }
}
