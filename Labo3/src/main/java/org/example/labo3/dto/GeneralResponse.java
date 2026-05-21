package org.example.labo3.dto;

import java.time.LocalDateTime;

public class GeneralResponse<T> {

    private String message;
    private int status;
    private LocalDateTime timestamp;
    private String path;
    private T data;

    public GeneralResponse() {
    }

    public GeneralResponse(String message, int status, LocalDateTime timestamp, String path, T data) {
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
        this.path = path;
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }

    public T getData() {
        return data;
    }
}