package com.aganetic.ai.services;

import com.aganetic.ai.module.AiDto;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiService {

    @Autowired
    @Qualifier("ollama")
    ChatClient chatClient;


    public ResponseEntity<?> chat(String query) {
        var content = chatClient
                .prompt(query)
                .call()
                .content();
        return ResponseEntity.ok(content);
    }


    public ResponseEntity<?> chatOject(String query) {
        Prompt prompt = new Prompt(query);
        var content =  chatClient.prompt(prompt)
                .call()
                .entity(AiDto.class);
        return ResponseEntity.ok(content);
    }


    public ResponseEntity<?> chatList(String query) {
        Prompt prompt = new Prompt(query);
        var content =  chatClient.prompt(prompt)
                .call()
                .entity(new ParameterizedTypeReference<List<AiDto>>() {
                });
        return ResponseEntity.ok(content);
    }

}
