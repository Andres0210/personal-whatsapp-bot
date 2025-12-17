package com.autoflowbot.chat_service.service;

import com.autoflowbot.chat_service.dto.whatsapp_message.WhatsappWebhookDto;
import com.autoflowbot.chat_service.model.WhatsappMessages;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.Map;

public interface WhatsappMessageService {
    WhatsappMessages saveMessage(WhatsappWebhookDto message);

    String validateWebhook(Map<String, String> queryParams);

   void receiveMessage(WhatsappWebhookDto message) throws JsonProcessingException;
}
