package com.elgun.controller;


import com.elgun.domain.Wallet;
import com.elgun.dto.request.AmountRequest;
import com.elgun.dto.request.CreateWalletRequest;
import com.elgun.dto.request.TransferRequest;
import com.elgun.dto.response.WalletResponse;
import com.elgun.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {
    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public ResponseEntity<WalletResponse> createWallet(@Valid @RequestBody CreateWalletRequest request){
        String ownerName = request.getOwnerName();
        Wallet wallet = walletService.createWallet(ownerName);
        WalletResponse response = mapToResponse(wallet);
        return new ResponseEntity<>(response,HttpStatus.CREATED);

    }

    private WalletResponse mapToResponse(Wallet wallet){
        WalletResponse response = new WalletResponse();
        response.setId(wallet.getId());
        response.setBalance(wallet.getBalance());
        response.setOwnerName(wallet.getOwnerName());
        response.setStatus(wallet.getStatus());
        return response;
    }
    @PostMapping("/{id}/deposit")
    public ResponseEntity<WalletResponse> deposit(@Valid @RequestBody AmountRequest request,@PathVariable Long id){
        Wallet wallet = walletService.deposit(id,request.getAmount());
        WalletResponse response = mapToResponse(wallet);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<WalletResponse> withdraw(@Valid @RequestBody AmountRequest request,@PathVariable Long id){
        Wallet wallet = walletService.withdraw(id,request.getAmount());
        WalletResponse response = mapToResponse(wallet);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping("/{sourceWalletId}/transfer")
    public ResponseEntity<WalletResponse> transfer(@Valid @RequestBody TransferRequest request,@PathVariable Long sourceWalletId){
        Wallet wallet = walletService.transfer(sourceWalletId,request.getTargetWalletId(),request.getAmount());
        WalletResponse response = mapToResponse(wallet);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }


}
