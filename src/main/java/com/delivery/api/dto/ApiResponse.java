package com.delivery.api.dto;

public class ApiResponse<T> {

    private boolean success;
    private T response;
    private String message;

    public ApiResponse(boolean success, T response, String message) {
        this.success = success;
        this.response = response;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public T getResponse() {
        return response;
    }

    public String getMessage() {
        return message;
    }
}
