
package com.stock.controller;

import com.stock.dto.ChatRequest;
import com.stock.dto.ChatResponse;
import com.stock.service.CoinService;
import com.stock.service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:5173")
public class ChatController {

    @Autowired
    private GeminiService geminiService;
   
    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String reply = geminiService.getGeminiResponse(request.getMessage());
        return new ChatResponse(reply);
    }
}
