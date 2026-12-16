package com.example.transfers;

import java.time.YearMonth;

public interface TransferRepository {

    void add(DomesticTransfer transfer);

    int countInMonth(String customerId, YearMonth month);
}
