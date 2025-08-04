package com.example.demo.dto;

public class SubscriptionResponse {
    private String message;
    private String email;
    private boolean success;

    public void setMessage(String message) {
        this.message = message;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
