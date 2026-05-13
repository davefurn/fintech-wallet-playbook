package com.steerbit.app.wallet.controller;

import com.steerbit.app.wallet.dto.response.TransferResponse;
import com.steerbit.app.wallet.services.WalletService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@AllArgsConstructor
@RequestMapping("/api/")
class WalletController {
private WalletService walletService;

    @PostMapping("create/")
    private TransferResponse createWallet(){

    }


}
