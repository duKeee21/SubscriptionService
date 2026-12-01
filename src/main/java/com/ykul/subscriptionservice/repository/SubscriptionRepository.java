package com.ykul.subscriptionservice.repository;

import com.ykul.subscriptionservice.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {
    List<Subscription> findByTypeAndExpiresAtBefore(String type, LocalDateTime now);
}
