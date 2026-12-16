package com.example.transfers;

import java.time.YearMonth;

public interface TransferLog {

    void add(DomesticTransfer transfer);

    int countInMonth(String customerId, YearMonth month);
}
