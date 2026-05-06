package com.example.loggingmiddleware.model;

public class LogRequest {

    private String module;
    private String status;
    private String source;
    private String description;

    public LogRequest() {
    }

    public LogRequest(String module, String status, String source, String description) {
        this.module = module;
        this.status = status;
        this.source = source;
        this.description = description;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}