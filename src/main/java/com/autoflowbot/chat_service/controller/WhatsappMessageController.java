package com.autoflowbot.chat_service.controller;

import com.autoflowbot.chat_service.dto.whatsapp_message.WhatsappWebhookDto;
import com.autoflowbot.chat_service.model.WhatsappMessages;
import com.autoflowbot.chat_service.service.WhatsappMessageService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/whatsapp/messages")

public class WhatsappMessageController {

    private final WhatsappMessageService whatsappMessageService;

    public WhatsappMessageController(WhatsappMessageService whatsappMessageService) {
        this.whatsappMessageService = whatsappMessageService;
    }

    @PostMapping("/receive")
    public ResponseEntity<WhatsappMessages> saveMessage(@RequestBody WhatsappWebhookDto body) throws JsonProcessingException {
        whatsappMessageService.receiveMessage(body);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/receive")
    public ResponseEntity<String> validateWebhook(@RequestParam Map<String, String> queryParams) {
        String response = whatsappMessageService.validateWebhook(queryParams);
        return ResponseEntity.ok(response);
    }

    private String pretty(Object obj) {
        try {
            return new com.fasterxml.jackson.databind.ObjectMapper()
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(obj);
        } catch (Exception e) {
            return obj.toString();
        }
    }
}
