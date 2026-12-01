package com.ykul.subscriptionservice.dto;

import java.time.LocalDateTime;

public record SubscriptionDto(
        String login,
        String type,
        LocalDateTime expiresAt
) {

}