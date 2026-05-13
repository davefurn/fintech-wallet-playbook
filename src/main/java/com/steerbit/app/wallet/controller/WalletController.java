package com.steerbit.app.wallet.controller;

import com.steerbit.app.wallet.domain.entity.Wallet;
import com.steerbit.app.wallet.dto.response.WalletDto;
import com.steerbit.app.wallet.dto.request.TransferRequest;
import com.steerbit.app.wallet.dto.response.TransferResponse;
import com.steerbit.app.wallet.services.WalletService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
class WalletController {
private WalletService walletService;

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> makeTransfer(@RequestBody @Valid TransferRequest transferRequest){

    TransferResponse response = walletService.sendMoney(transferRequest);

    return ResponseEntity.ok(response);

    }

    @PostMapping("/create")
    public ResponseEntity<WalletDto> createWallet(@RequestBody @Valid String name){
        WalletDto response = walletService.createWallet(name);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/all")
    public ResponseEntity<List<Wallet> >getAllWallets(){
        List<Wallet> wallets =  walletService.findAllWallets();
        return ResponseEntity.ok(wallets);
    }

    @GetMapping("/wallet/{id}")
    public ResponseEntity<Wallet> getAWallet(@PathVariable @Valid Long id){
        Wallet wallet =  walletService.findWallet(id);
        return ResponseEntity.ok(wallet);
    }


}
