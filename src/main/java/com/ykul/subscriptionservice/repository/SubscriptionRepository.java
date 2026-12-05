package com.ykul.subscriptionservice.repository;

import com.ykul.subscriptionservice.entity.Subscription;
import com.ykul.subscriptionservice.entity.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {
    List<Subscription> findByTypeAndExpiresAtBefore(SubscriptionType type, LocalDateTime now);
}
