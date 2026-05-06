package com.example.loggingmiddleware.service;

import org.springframework.stereotype.Service;

@Service
public class LoggingService {

    public void writeLog(String module, String status, String source, String description) {

        System.out.println(
                "[" + status + "] "
                + module + " : "
                + source + " -> "
                + description
        );
    }
}