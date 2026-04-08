package com.example.rest.exception;

import java.util.List;

public class ErrorResponse {
    private int status;
    private String message;
    private long timeStamp;
    private List<String> details;

    public ErrorResponse() {}

    public ErrorResponse(int status, String message, long timeStamp) {
        this.status = status;
        this.message = message;
        this.timeStamp = timeStamp;
    }

    public ErrorResponse(int status, String message, long timeStamp, List<String> details) {
        this.status = status;
        this.message = message;
        this.timeStamp = timeStamp;
        this.details = details;
    }

    // Getters and setters
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public long getTimeStamp() { return timeStamp; }
    public void setTimeStamp(long timeStamp) { this.timeStamp = timeStamp; }

    public List<String> getDetails() { return details; }
    public void setDetails(List<String> details) { this.details = details; }
}
