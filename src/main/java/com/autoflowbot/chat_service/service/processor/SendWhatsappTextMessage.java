package com.autoflowbot.chat_service.service.processor;

import com.autoflowbot.chat_service.client.MetaWhatsappClient;
import com.autoflowbot.chat_service.config.WhatsappMetaProperties;
import com.autoflowbot.chat_service.dto.whatsapp_message.SendTextMessageRequest;
import com.autoflowbot.chat_service.factory.WhatsappMessageFactory;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
public class SendWhatsappTextMessage {

    private final MetaWhatsappClient metaClient;
    private final WhatsappMetaProperties metaProperties;
    private final WhatsappMessageFactory messageFactory;


    public SendWhatsappTextMessage(WhatsappMessageFactory messageFactory, WhatsappMetaProperties metaProperties, MetaWhatsappClient metaClient) {
        this.messageFactory = messageFactory;
        this.metaProperties = metaProperties;
        this.metaClient = metaClient;
    }

    public void sendTextMessage(String to, String message) throws JsonProcessingException {
        SendTextMessageRequest request = messageFactory.createTextMessage(to, message);
        metaClient.sendTextMessage(
                metaProperties.getBaseUrl(),
                metaProperties.getToken(),
                metaProperties.getPhoneNumberId(),
                request
        );
    }
}
