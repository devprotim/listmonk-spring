package com.example.demo.dto;

public class SubscriptionRequest {
    private String email;
    private String name;

    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    } 

    
    public SubscriptionRequest() {

    }   

    public SubscriptionRequest(String email, String name){
        this.email = email;
        this.name = name;
    }
}


