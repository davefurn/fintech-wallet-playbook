package com.steerbit.app.wallet.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferRequest {
    private long senderID;
    private long receiverID;
    private BigDecimal amount;
}
