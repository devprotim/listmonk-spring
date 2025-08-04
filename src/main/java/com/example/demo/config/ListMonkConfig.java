package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ListMonkConfig {

    @Value("${listmonk.api.base.url}")
    private String baseUrl;

    @Value("${listmonk.api.username}")
    private String username;

    @Value("${listmonk.api.password}")
    private String password;

    @Bean
    public WebClient listMonkWebClient() {
        return WebClient.builder().baseUrl(baseUrl).defaultHeaders(headers -> headers.setBasicAuth(username, password))
                .build();
    }
}
