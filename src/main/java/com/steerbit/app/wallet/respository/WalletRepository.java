package com.steerbit.app.wallet.respository;

import com.steerbit.app.wallet.domain.entity.Wallet;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface WalletRepository extends JpaRepository<Wallet, Long> {
   Optional<Wallet> findWalletsByIdI(Long id);

}