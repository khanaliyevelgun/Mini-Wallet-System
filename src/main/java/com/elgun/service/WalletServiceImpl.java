package com.elgun.service;

import com.elgun.domain.Transaction;
import com.elgun.domain.Wallet;
import com.elgun.domain.enums.TransactionStatus;
import com.elgun.domain.enums.TransactionType;
import com.elgun.domain.enums.WalletStatus;
import com.elgun.exception.SameWalletTransferException;
import com.elgun.exception.InsufficientBalanceException;
import com.elgun.exception.InvalidAmountException;
import com.elgun.exception.WalletNotFoundException;
import com.elgun.repository.TransactionRepository;
import com.elgun.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
@Transactional
public class WalletServiceImpl implements WalletService{
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public WalletServiceImpl(WalletRepository walletRepository, TransactionRepository transactionRepository) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;

    }

    @Override
    public Wallet createWallet(String ownerName) {
        Wallet wallet=new Wallet();
        wallet.setOwnerName(ownerName);
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setStatus(WalletStatus.ACTIVE);
        return walletRepository.save(wallet);

    }


    @Override
    public Wallet deposit(Long walletId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO)<=0){
            throw new InvalidAmountException("Amount must be positive");
        }
        Wallet wallet = walletRepository.findByIdAndStatus(walletId,WalletStatus.ACTIVE).orElseThrow(()->new WalletNotFoundException("Wallet may not be active or wallet is not found with id:"+walletId));

        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepository.save(wallet);
        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setTargetWallet(wallet);
        transaction.setType(TransactionType.DEPOSIT);
        transaction.setStatus(TransactionStatus.SUCCESS);
        transaction.setCreatedAt(LocalDateTime.now());
        transactionRepository.save(transaction);
        return wallet;
    }

    @Override
    public Wallet withdraw(Long walletId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO)<=0){
            throw new InvalidAmountException("Amount must be positive");
        }
        Wallet wallet = walletRepository.findByIdAndStatus(walletId,WalletStatus.ACTIVE).orElseThrow(()->new WalletNotFoundException("Wallet may not be active or wallet is not found with id:"+walletId));
        if (wallet.getBalance().compareTo(amount)<0){
            Transaction failedTransaction = new Transaction();
            failedTransaction.setSourceWallet(wallet);
            failedTransaction.setAmount(amount);
            failedTransaction.setStatus(TransactionStatus.FAILED);
            failedTransaction.setType(TransactionType.WITHDRAW);
            failedTransaction.setCreatedAt(LocalDateTime.now());
            transactionRepository.save(failedTransaction);
            throw new InsufficientBalanceException("Balance is not sufficient");
        }
        wallet.setBalance(wallet.getBalance().subtract(amount));
        walletRepository.save(wallet);
        Transaction successTx = new Transaction();
        successTx.setSourceWallet(wallet);
        successTx.setAmount(amount);
        successTx.setType(TransactionType.WITHDRAW);
        successTx.setStatus(TransactionStatus.SUCCESS);
        successTx.setCreatedAt(LocalDateTime.now());
        transactionRepository.save(successTx);
        return wallet;

    }

    @Override
    public Wallet transfer(Long sourceWalletId, Long targetWalletId, BigDecimal amount) {
        if (Objects.equals(sourceWalletId, targetWalletId)){
            throw new SameWalletTransferException("Source and Target accounts are same");
        }
        if (amount.compareTo(BigDecimal.ZERO)<=0){
            throw new InvalidAmountException("Amount must be positive");
        }
        Wallet sourceWallet = walletRepository.findByIdAndStatus(sourceWalletId,WalletStatus.ACTIVE).orElseThrow(()->new WalletNotFoundException("Wallet may not be active or wallet is not found with id:"+sourceWalletId));
        Wallet targetWallet = walletRepository.findByIdAndStatus(targetWalletId,WalletStatus.ACTIVE).orElseThrow(()->new WalletNotFoundException("Wallet may not be active or wallet is not found with id:"+targetWalletId));
        if (sourceWallet.getBalance().compareTo(amount)<0){
            Transaction failedTransaction = new Transaction();
            failedTransaction.setSourceWallet(sourceWallet);
            failedTransaction.setTargetWallet(targetWallet);
            failedTransaction.setAmount(amount);
            failedTransaction.setStatus(TransactionStatus.FAILED);
            failedTransaction.setType(TransactionType.TRANSFER);
            failedTransaction.setCreatedAt(LocalDateTime.now());
            transactionRepository.save(failedTransaction);
            throw new InsufficientBalanceException("Balance is not sufficient");
        }
        sourceWallet.setBalance(sourceWallet.getBalance().subtract(amount));
        targetWallet.setBalance(targetWallet.getBalance().add(amount));
        walletRepository.save(sourceWallet);
        walletRepository.save(targetWallet);
        Transaction successTransaction = new Transaction();
        successTransaction.setSourceWallet(sourceWallet);
        successTransaction.setTargetWallet(targetWallet);
        successTransaction.setAmount(amount);
        successTransaction.setType(TransactionType.TRANSFER);
        successTransaction.setStatus(TransactionStatus.SUCCESS);
        successTransaction.setCreatedAt(LocalDateTime.now());
        transactionRepository.save(successTransaction);
        return sourceWallet;

    }

}
