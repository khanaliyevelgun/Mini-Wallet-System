package com.elgun.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class TransferRequest {
    @NotNull
    @Positive
    private Long targetWalletId;
    @NotNull
    @Positive
    private BigDecimal amount;

    public TransferRequest() {
    }

    public TransferRequest(Long targetWalletId, BigDecimal amount) {
        this.targetWalletId = targetWalletId;
        this.amount = amount;
    }

    public Long getTargetWalletId() {
        return targetWalletId;
    }

    public void setTargetWalletId(Long targetWalletId) {
        this.targetWalletId = targetWalletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
