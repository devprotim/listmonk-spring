package com.example.demo.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.demo.dto.SubscriptionResponse;
import com.example.demo.dto.SubscriptionRequest;

@Service
public class NewsLetterService {
    private final WebClient webClient;

    public NewsLetterService(WebClient listmonkClient) {
        this.webClient = listmonkClient;
    }

    public SubscriptionResponse subscribeUser(SubscriptionRequest request) {
        // implement listmonk api call
        SubscriptionResponse response = new SubscriptionResponse();
        response.setMessage("success!");
        response.setEmail(request.getEmail());
        response.setSuccess(true);
        return response;
    }
}
