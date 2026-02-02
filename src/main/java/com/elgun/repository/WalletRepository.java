package com.elgun.repository;

import com.elgun.domain.Wallet;
import com.elgun.domain.enums.TransactionStatus;
import com.elgun.domain.enums.WalletStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet,Long> {
    Optional<Wallet> findByIdAndStatus(Long id,WalletStatus status);
}
