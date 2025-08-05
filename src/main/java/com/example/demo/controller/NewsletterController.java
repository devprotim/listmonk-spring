package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.SubscriptionRequest;
import com.example.demo.dto.SubscriptionResponse;
import com.example.demo.service.NewsLetterService;

import java.util.concurrent.Flow.Subscription;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/newsletter")
public class NewsletterController {
    private final NewsLetterService newsletterService;

    public NewsletterController(NewsLetterService newsletterService) {
        this.newsletterService = newsletterService;
    }

    @PostMapping("/subscribe")
    public SubscriptionResponse subscribe(@RequestBody SubscriptionRequest request) {
        // TODO: process POST request

        return newsletterService.subscribeUser(request);
    }

}
