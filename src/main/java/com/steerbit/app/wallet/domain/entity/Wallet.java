package com.steerbit.app.wallet.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "wallet")
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false, length = 11)
    private Long id;


    @Column(name="amount")
    BigDecimal amount;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "createdAt", nullable = false)
    LocalDate createDate;

    @Column(name = "updatedAt")
    LocalDate updatedDate;


}