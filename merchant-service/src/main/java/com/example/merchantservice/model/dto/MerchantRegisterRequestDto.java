package com.example.merchantservice.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MerchantRegisterRequestDto {

    @NotBlank(message = "merchantCode is required")
    private String merchantCode;

    @NotBlank(message = "businessName is required")
    private String businessName;

    @NotNull(message = "userId is required")
    private Long userId;

    @Email(message = "email must be valid")
    @NotBlank(message = "email is required")
    private String email;

    public String getMerchantCode() {
        return merchantCode;
    }

    public void setMerchantCode(String merchantCode) {
        this.merchantCode = merchantCode;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
