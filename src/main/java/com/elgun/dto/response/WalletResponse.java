package com.elgun.dto.response;

import com.elgun.domain.enums.WalletStatus;

import java.math.BigDecimal;

public class WalletResponse {
    private Long id;
    private String ownerName;
    private BigDecimal balance;
    private WalletStatus status;

    public WalletResponse() {
    }

    public WalletResponse(Long id, String ownerName, BigDecimal balance, WalletStatus status) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = balance;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public WalletStatus getStatus() {
        return status;
    }

    public void setStatus(WalletStatus status) {
        this.status = status;
    }
}
