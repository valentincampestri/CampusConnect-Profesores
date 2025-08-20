package com.campusconnect.teachersportal.common.utils;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class IdempotencyService {
    
    private final ConcurrentHashMap<String, Boolean> processedKeys = new ConcurrentHashMap<>();
    
    public boolean isProcessed(String key) {
        return processedKeys.containsKey(key);
    }
    
    public void markProcessed(String key) {
        processedKeys.put(key, true);
    }
}
