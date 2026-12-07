package com.ykul.subscriptionservice.scheduler;

import com.ykul.subscriptionservice.entity.Subscription;
import com.ykul.subscriptionservice.entity.SubscriptionType;
import com.ykul.subscriptionservice.repository.SubscriptionRepository;
import com.ykul.subscriptionservice.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubscriptionScheduler {

    private final SubscriptionRepository repository;
    private final SubscriptionService subscriptionService;

    @Scheduled(cron = "0 * * * * *")
    public void expireSubscriptions() {
        List<Subscription> expired = repository.findByTypeAndExpiresAtBefore(SubscriptionType.PAID, LocalDateTime.now());

        for (Subscription sub : expired) {
            try {
                subscriptionService.expireSingleSubscription(sub);
            } catch (Exception e) {
                log.error("Ошибка при обновлении подписки {}", sub.getLogin(), e);
            }
        }
    }
}