package com.ykul.subscriptionservice.scheduler;

import com.ykul.subscriptionservice.entity.Subscription;
import com.ykul.subscriptionservice.entity.SubscriptionType;
import com.ykul.subscriptionservice.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubscriptionScheduler {

    private final SubscriptionRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(cron = "0 * * * * *")
    @Transactional
    public void expireSubscriptions() {
        List<Subscription> expired =
                repository.findByTypeAndExpiresAtBefore(SubscriptionType.PAID, LocalDateTime.now());
        for (Subscription sub : expired) {
            sub.setType(SubscriptionType.FREE);
            repository.save(sub);
            kafkaTemplate.send("subscription-expired", sub.getLogin());
        }
    }
}
