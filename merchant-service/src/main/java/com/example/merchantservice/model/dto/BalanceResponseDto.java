package com.example.merchantservice.model.dto;

import java.math.BigDecimal;

public class BalanceResponseDto {
    private Long merchantId;
    private BigDecimal availableBalance;

    public BalanceResponseDto() {
    }

    public BalanceResponseDto(Long merchantId, BigDecimal availableBalance) {
        this.merchantId = merchantId;
        this.availableBalance = availableBalance;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public BigDecimal getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(BigDecimal availableBalance) {
        this.availableBalance = availableBalance;
    }
}
