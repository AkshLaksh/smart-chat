package com.aibackend.smartchat.controller;

import com.aibackend.smartchat.dto.ChatRequest;
import com.aibackend.smartchat.service.ChatService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // Simple chat - returns full response at once
    @PostMapping
    public String chat(@RequestBody ChatRequest request) {
        return chatService.chat(request.message(), request.sessionId());
    }

    // Streaming chat - returns tokens as they arrive (SSE)
    @PostMapping(value = "/stream",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChat(@RequestBody ChatRequest request) {
        return chatService.streamChat(request.message(), request.sessionId());
    }
}