package com.steerbit.app.wallet.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransferResponse {
    private long recipientID;
    private long sendID;
    private String senderName;
    private String recipientName;
    private BigDecimal amount;
    private LocalDateTime timeCompleted;

}
