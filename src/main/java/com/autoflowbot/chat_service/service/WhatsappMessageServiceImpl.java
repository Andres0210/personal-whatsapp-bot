package com.autoflowbot.chat_service.service;

import com.autoflowbot.chat_service.dto.whatsapp_message.Answer;
import com.autoflowbot.chat_service.dto.whatsapp_message.WhatsappWebhookDto;
import com.autoflowbot.chat_service.mapper.WhatsappMessageMapper;
import com.autoflowbot.chat_service.model.WhatsappMessages;
import com.autoflowbot.chat_service.repository.WhatsappMessageRepository;
import com.autoflowbot.chat_service.service.processor.GetIAResponse;
import com.autoflowbot.chat_service.service.processor.SendWhatsappTextMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Slf4j
@Service
public class WhatsappMessageServiceImpl implements WhatsappMessageService {

    private final WhatsappMessageRepository messageRepository;
    private final WhatsappMessageMapper messageMapper;
    private final SendWhatsappTextMessage sendWhatsappTextMessage;
    private final GetIAResponse getIAResponse;

    @Value("${webhook.validation.key}") // Change to application properties
    private String verifyToken;

    public WhatsappMessageServiceImpl(WhatsappMessageRepository messageRepository, WhatsappMessageMapper messageMapper,
                                      SendWhatsappTextMessage sendWhatsappTextMessage, GetIAResponse getIAResponse) {
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
        this.sendWhatsappTextMessage = sendWhatsappTextMessage;
        this.getIAResponse = getIAResponse;
    }

    @Override
    public WhatsappMessages saveMessage(WhatsappWebhookDto message) {
        WhatsappMessages whatsappMessages = messageMapper.fromWebhookDto(message);
        return messageRepository.save(whatsappMessages);
    }

    @Override
    public String validateWebhook(Map<String, String> queryParams) {
        String mode = queryParams.get("hub.mode");
        System.out.println("mode: " + mode);
        String token = queryParams.get("hub.verify_token");
        System.out.println("token: " + token);
        String challenge = queryParams.get("hub.challenge");
        System.out.println("challenge: " + challenge);
        if ("subscribe".equals(mode) && this.verifyToken.equals(token)) {
            return challenge;
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid webhook validation request");
    }

    @Override
    public void receiveMessage(WhatsappWebhookDto message) throws JsonProcessingException {

        var entry = message.getEntry();
        if (entry == null || entry.isEmpty()) {
            return;
        }

        var changes = entry.get(0).getChanges();
        if (changes == null || changes.isEmpty()) {
            return;
        }
        var value = changes.get(0).getValue();

        if (value == null || value.getMessages() == null || value.getMessages().isEmpty()) {
            return;
        }

        var contacto = value.getContacts().get(0).getProfile().getName();


        var incomingMessage = value.getMessages().get(0);
        String phoneNumberIn = incomingMessage.getFrom();

        String messageType = incomingMessage.getType();

        if (!"text".equals(messageType)) {
            return;
        }

        if (incomingMessage.getText() == null ||
                incomingMessage.getText().getBody() == null ||
                incomingMessage.getText().getBody().isBlank()) {
            return;
        }
        String messageBody = incomingMessage.getText().getBody();
        Answer mensajeRespuesta = getIAResponse.getIAResponse(messageBody, phoneNumberIn, contacto);
        sendWhatsappTextMessage.sendTextMessage(phoneNumberIn, mensajeRespuesta.getAnswer());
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
