package com.elgun.repository;

import com.elgun.domain.Transaction;
import com.elgun.domain.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    List<Transaction> findBySourceWalletOrTargetWalletOrderByCreatedAtDesc(Wallet sourceWallet, Wallet targetWallet);

}
