package com.ykul.subscriptionservice.repository;

import com.ykul.subscriptionservice.entity.Subscription;
import com.ykul.subscriptionservice.entity.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findByLogin(String login);
    List<Subscription> findByTypeAndExpiresAtBefore(SubscriptionType type, LocalDateTime now);
}