package com.example.transactionservice.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class TransferRequestDto {

    @NotNull
    private long fromWalletId;

    @NotNull
    private long toWalletId;

    @NotNull
    @Positive
    private BigDecimal amount;

    private String description;

    public long getFromWalletId() {
        return fromWalletId;
    }

    public void setFromWalletId(long fromWalletId) {
        this.fromWalletId = fromWalletId;
    }

    public long getToWalletId() {
        return toWalletId;
    }

    public void setToWalletId(long toWalletId) {
        this.toWalletId = toWalletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
