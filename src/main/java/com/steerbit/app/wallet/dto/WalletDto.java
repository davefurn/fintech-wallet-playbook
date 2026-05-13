package com.steerbit.app.wallet.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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