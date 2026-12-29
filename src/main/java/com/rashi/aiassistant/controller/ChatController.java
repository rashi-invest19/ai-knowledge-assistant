
package com.rashi.aiassistant.controller;

import com.rashi.aiassistant.dto.ChatRequest;
import com.rashi.aiassistant.dto.ChatResponse;
import com.rashi.aiassistant.service.ChatService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String answer = chatService.askQuestion(
                request.question()
        );

        return new ChatResponse(
                request.question(),
                answer
        );
    }
}
