package com.example.transactionservice.client;

import com.example.transactionservice.model.dto.MerchantResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MerchantServiceClientFallback implements MerchantServiceClient {

    private static final Logger logger = LoggerFactory.getLogger(MerchantServiceClientFallback.class);

    @Override
    public MerchantResponseDto getMerchantById(Long merchantId) {
        logger.error("Merchant Service is down. Fallback triggered for getMerchantById({})", merchantId);
        return createEmptyMerchantResponse();
    }

    @Override
    public MerchantResponseDto credit(Long merchantId, BigDecimal amount) {
        logger.error("Merchant Service credit failed. Fallback triggered for merchantId: {}, amount: {}", merchantId, amount);
        return createEmptyMerchantResponse();
    }

    private MerchantResponseDto createEmptyMerchantResponse() {
        MerchantResponseDto merchantResponseDto = new MerchantResponseDto();
        merchantResponseDto.setAvailableBalance(BigDecimal.ZERO);
        merchantResponseDto.setDescription("Service temporarily unavailable");
        return merchantResponseDto;
    }
}
