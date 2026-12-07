package com.ykul.subscriptionservice.dto;

import com.ykul.subscriptionservice.entity.SubscriptionType;

import java.time.LocalDateTime;

public record SubscriptionDto(
        String login,
        SubscriptionType type,
        LocalDateTime expiresAt
) {}