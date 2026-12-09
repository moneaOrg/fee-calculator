package com.example.transfers;

import java.time.YearMonth;

public interface TransferLog {

    void record(DomesticTransfer transfer);

    int countInMonth(String customerId, YearMonth month);
}
