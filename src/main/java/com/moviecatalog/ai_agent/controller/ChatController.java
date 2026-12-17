package com.moviecatalog.ai_agent.controller;

import com.moviecatalog.ai_agent.dto.api.AgentResponse;
import com.moviecatalog.ai_agent.dto.api.ChatRequest;
import com.moviecatalog.ai_agent.service.ChatService;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping(path = "/api")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ChatController {
    
    ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("chat")
    public ResponseEntity<AgentResponse> chat(@RequestBody ChatRequest request) {
        AgentResponse response = chatService.sendMessage(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping(path = "chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChat(@RequestBody ChatRequest request) {
        return chatService.streamMessage(request);
    }
}
