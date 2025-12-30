package com.autoflowbot.chat_service.service.processor;

import com.autoflowbot.chat_service.client.MetaWhatsappClient;
import com.autoflowbot.chat_service.dto.whatsapp_message.Answer;
import org.springframework.stereotype.Service;

@Service
public class GetIAResponse {

    private final MetaWhatsappClient metaClient;

    public GetIAResponse(MetaWhatsappClient metaClient) {
        this.metaClient = metaClient;
    }

    public Answer getIAResponse(String message, String username, String name) {
        return metaClient.sendMessageToAi(message, username, name);
    }
}
