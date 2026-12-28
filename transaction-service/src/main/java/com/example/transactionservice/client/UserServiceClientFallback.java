package com.example.transactionservice.client;

import com.example.transactionservice.model.dto.UserResponseDto;
import com.example.transactionservice.model.enums.UserStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class UserServiceClientFallback implements UserServiceClient {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceClientFallback.class);

    @Override
    public UserResponseDto getCurrentUser() {
        logger.error("getCurrentUser, User Service is down or slow. Returning fallback response.");

        UserResponseDto fallback = new UserResponseDto();
        fallback.setUserId(0L);
        fallback.setUsername("fallback-user");
        fallback.setUserStatus(UserStatus.INACTIVE);
        fallback.setEmail("fallback@example.com");
        fallback.setFullName("System Fallback");

        return fallback;
    }

}
