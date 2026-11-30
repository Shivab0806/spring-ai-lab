package com.spring.ai.service;

import com.spring.ai.exception.TokenLimitExceedException;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class TokenUsageService {

    private static final int TOKEN_LIMIT = 1000; // Example token limit
    private static final ConcurrentHashMap<Long, AtomicInteger> userTokenUsageMap = new ConcurrentHashMap<>();


    public void validateTokenUsage(Long userId, int tokensToUse) {

        userTokenUsageMap.compute(userId, (id, currentUsage) -> {

            int existingUsage = currentUsage == null ? 0 : currentUsage.get();
            int newUsage = existingUsage + tokensToUse;

            if (newUsage > TOKEN_LIMIT) {
                throw new TokenLimitExceedException(
                        "Token limit exceeded for user: " + userId
                );
            }
            return new AtomicInteger(newUsage);
        });
    }

}
