package com.ykul.subscriptionservice.controller;

import com.ykul.subscriptionservice.dto.SubscriptionDto;
import com.ykul.subscriptionservice.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionRepository repository;

    @GetMapping("/{login}")
    public ResponseEntity<SubscriptionDto> get(@PathVariable String login) {
        return repository.findById(login)
                .map(s -> new SubscriptionDto(s.getLogin(), s.getType(), s.getExpiresAt()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}