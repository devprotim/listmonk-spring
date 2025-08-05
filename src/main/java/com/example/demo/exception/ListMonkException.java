package com.example.demo.exception;

public class ListMonkException extends RuntimeException {

    public ListMonkException(String message) {
        super(message);
    }

    public ListMonkException(String message, Throwable cause) {
        super(message, cause);
    }
}
