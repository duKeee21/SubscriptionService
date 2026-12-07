package com.ykul.subscriptionservice.controller;

import com.ykul.subscriptionservice.dto.SubscriptionDto;
import com.ykul.subscriptionservice.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping("/{login}")
    public ResponseEntity<SubscriptionDto> get(@PathVariable String login) {
        return ResponseEntity.ok(subscriptionService.getByLogin(login));
    }
}