package com.elgun.service;

import com.elgun.domain.Wallet;

import java.math.BigDecimal;

public interface WalletService {
    Wallet createWallet(String ownerName);
    Wallet deposit(Long walletId, BigDecimal amount);
    Wallet withdraw(Long walletId,BigDecimal amount);
    Wallet transfer(Long sourceWalletId,Long targetWalletId,BigDecimal amount);
}
