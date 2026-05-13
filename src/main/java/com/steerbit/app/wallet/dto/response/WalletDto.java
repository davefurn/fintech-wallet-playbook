package com.steerbit.app.wallet.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO for {@link com.steerbit.app.wallet.domain.entity.Wallet}
 */
@Data
@Builder
public class WalletDto{
   private Long id;
   private BigDecimal amount;
   private LocalDate createDate;
   private String name;

}