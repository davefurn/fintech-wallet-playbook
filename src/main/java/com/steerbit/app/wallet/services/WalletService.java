package com.steerbit.app.wallet.services;

import com.steerbit.app.wallet.domain.entity.Transaction;
import com.steerbit.app.wallet.domain.entity.Wallet;
import com.steerbit.app.wallet.dto.request.TransferRequest;
import com.steerbit.app.wallet.dto.response.TransferResponse;
import com.steerbit.app.wallet.dto.response.WalletDto;
import com.steerbit.app.wallet.respository.TransactionRepository;
import com.steerbit.app.wallet.respository.WalletRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class WalletService {

   private WalletRepository walletRepository;
   private TransactionRepository transactionRepository;



   @Transactional
   public TransferResponse sendMoney(TransferRequest transferRequest) {

      var walletSender = walletRepository.findById(transferRequest.getSenderID()).orElseThrow(()-> new ResourceNotFoundException("Wallet not found"));
      var walletReceiver = walletRepository.findById(transferRequest.getReceiverID()).orElseThrow(()-> new ResourceNotFoundException("Wallet not found"));
      BigDecimal balanceSender = walletSender.getAmount();
      BigDecimal balanceReceiver = walletReceiver.getAmount();

      BigDecimal newBalanceSender = debitAccount(balanceSender, transferRequest.getAmount());
      walletSender.setAmount(newBalanceSender);
      walletSender.setUpdatedDate(LocalDate.now());


      BigDecimal newBalanceReceiver = creditAccount(balanceReceiver, transferRequest.getAmount());
      walletReceiver.setAmount(newBalanceReceiver);
      walletReceiver.setUpdatedDate(LocalDate.now());

      Transaction transaction = Transaction.builder()
              .senderWallet(walletSender)
              .receiverWallet(walletReceiver)
              .amount(transferRequest.getAmount())
              .build();
      transactionRepository.save(transaction);

      return TransferResponse.builder()
              .recipientID(transferRequest.getReceiverID())
              .sendID(transferRequest.getSenderID())
              .recipientName(walletReceiver.getName())
              .senderName(walletSender.getName())
              .amount(transferRequest.getAmount())
              .timeCompleted(LocalDateTime.now())
              .build();
   }

   @Transactional
   public WalletDto createWallet(String name){
      Wallet wallet = Wallet.builder()
              .name(name)
              .amount(BigDecimal.ZERO)
              .createDate(LocalDate.now())
              .build();
     Wallet savedWallet = walletRepository.save(wallet);

return WalletDto.builder()
        .name(name)
        .amount(BigDecimal.ZERO)
        .createDate(LocalDate.now())
        .id(savedWallet.getId())
        .build();
   }

   public List<Wallet> findAllWallets(){
      return walletRepository.findAll();
   }

   public Wallet findWallet(Long id){
      return walletRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Wallet not found with id "+ id));
   }


    BigDecimal debitAccount(BigDecimal balanceSender, BigDecimal amount){
      if(balanceSender.compareTo(amount) < 0){
         throw new IllegalArgumentException("Insufficient Balance");
      }
      return balanceSender.subtract(amount);
   }
   BigDecimal creditAccount (BigDecimal balanceSender, BigDecimal amount){
      return balanceSender.add(amount);
   }

}
