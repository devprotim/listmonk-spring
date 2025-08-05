package com.example.demo.dto;

public class ErrorResponse {
    private String error;
    private String code;
    private boolean success;

    public ErrorResponse(String error, String code, boolean success) {
        this.error = error;
        this.code = code;
        this.success = success;
    }

    public String getError() {
        return error;
    }

    public String getCode() {
        return code;
    }

    public boolean isSuccess() {
        return success;
    }

}