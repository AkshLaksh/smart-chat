package com.aibackend.smartchat.dto;

// Java 21 record - clean and concise
public record ChatRequest(
        String message,
        String sessionId   // used to maintain conversation memory
) {}