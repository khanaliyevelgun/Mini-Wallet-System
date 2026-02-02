package com.elgun.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateWalletRequest {
    @NotNull
    @NotBlank
    private String ownerName;

    public String getOwnerName() {
        return ownerName;
    }

    public CreateWalletRequest() {
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public CreateWalletRequest(String ownerName) {
        this.ownerName = ownerName;
    }
}
