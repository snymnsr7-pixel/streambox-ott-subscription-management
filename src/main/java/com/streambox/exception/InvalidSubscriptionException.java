package com.streambox.exception;

public class InvalidSubscriptionException extends Exception {

    private static final long serialVersionUID = 1L;

    public InvalidSubscriptionException(String message) {
        super(message);
    }
}
