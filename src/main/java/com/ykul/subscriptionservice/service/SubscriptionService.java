package com.ykul.subscriptionservice.service;

import com.ykul.subscriptionservice.dto.SubscriptionDto;
import com.ykul.subscriptionservice.entity.Subscription;
import com.ykul.subscriptionservice.entity.SubscriptionType;
import com.ykul.subscriptionservice.outbox.OutboxEvent;
import com.ykul.subscriptionservice.outbox.OutboxEventRepository;
import com.ykul.subscriptionservice.outbox.OutboxStatus;
import com.ykul.subscriptionservice.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository repository;
    private final OutboxEventRepository outboxRepository;

    public SubscriptionDto getByLogin(String login) {
        return repository.findByLogin(login)
                .map(subscription -> new SubscriptionDto(subscription.getLogin(), subscription.getType(), subscription.getExpiresAt()))
                .orElseThrow(() -> new RuntimeException("Подписка не найдена"));
    }

    @Transactional
    public void expireSingleSubscription(Subscription sub) {
        sub.setType(SubscriptionType.FREE);
        repository.save(sub);

        OutboxEvent outbox = new OutboxEvent();
        outbox.setId(UUID.randomUUID());
        outbox.setAggregateId(sub.getLogin());
        outbox.setPayload(sub.getLogin());
        outbox.setStatus(OutboxStatus.PENDING);
        outbox.setCreatedAt(Instant.now());

        outboxRepository.save(outbox);
    }
}