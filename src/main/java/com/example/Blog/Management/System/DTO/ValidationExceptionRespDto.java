package com.example.Blog.Management.System.DTO;

import java.time.LocalDateTime;
import java.util.Map;

public class ValidationExceptionRespDto {
    private LocalDateTime timstamp;
    private int statusCode;
    private String error;
    private String message;
    private String path;
    private Map<String,String> fieldErrors;

    public ValidationExceptionRespDto(LocalDateTime timstamp, int statusCode, String error, String message, String path, Map<String, String> fieldErrors) {
        this.timstamp = timstamp;
        this.statusCode = statusCode;
        this.error = error;
        this.message = message;
        this.path = path;
        this.fieldErrors = fieldErrors;
    }

    public LocalDateTime getTimstamp() {
        return timstamp;
    }

    public void setTimstamp(LocalDateTime timstamp) {
        this.timstamp = timstamp;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(Map<String, String> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }
}
