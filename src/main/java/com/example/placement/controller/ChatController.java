package com.example.placement.controller;

import com.example.placement.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api") // ✅ IMPORTANT (matches frontend)
@CrossOrigin(origins = "http://localhost:5173")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> request) {

        String userMessage = request.get("message");

        if (userMessage == null || userMessage.isEmpty()) {
            return Map.of("reply", "Message cannot be empty");
        }

        String reply = chatService.getResponse(userMessage);

        return Map.of("reply", reply);
    }
}