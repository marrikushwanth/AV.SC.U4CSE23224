package com.example.loggingmiddleware.utils;

import com.example.loggingmiddleware.service.LoggingService;

public class LogUtil {

    public static void info(LoggingService loggingService, String packageName, String message) {
        loggingService.log("backend", "info", packageName, message);
    }

    public static void error(LoggingService loggingService, String packageName, String message) {
        loggingService.log("backend", "error", packageName, message);
    }
}