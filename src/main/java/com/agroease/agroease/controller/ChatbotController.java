package com.agroease.agroease.controller;

import com.agroease.agroease.service.ChatbotService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/chatbot")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @PostMapping("/ask")
    public Map<String,String> ask(@RequestBody Map<String,String> body){

        String question = body.get("message");

        String reply = chatbotService.getResponse(question);

        return Map.of("reply",reply);
    }
}
