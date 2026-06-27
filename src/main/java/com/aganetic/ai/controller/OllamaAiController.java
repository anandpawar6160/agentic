package com.aganetic.ai.controller;

import com.aganetic.ai.services.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ollama")
public class OllamaAiController {

    @Autowired
    AiService aiService;

    @GetMapping("/chat")
    public ResponseEntity<?> chat(@RequestParam String query){
        return aiService.chat(query);
    }

    @GetMapping("/object/chat")
    public ResponseEntity<?> chatObject(@RequestParam String query){
        return aiService.chatOject(query);
    }

    @GetMapping("/list/chat")
    public ResponseEntity<?> chatList(@RequestParam String query){
        return aiService.chatList(query);
    }

}

