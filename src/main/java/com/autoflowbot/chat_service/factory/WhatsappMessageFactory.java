package com.autoflowbot.chat_service.factory;

import com.autoflowbot.chat_service.dto.whatsapp_message.SendTextMessageRequest;
import org.springframework.stereotype.Component;

@Component
public class WhatsappMessageFactory {

    public SendTextMessageRequest createTextMessage(String to, String message) {
        return new SendTextMessageRequest(
                "whatsapp",
                "individual",
                to,
                "text",
                new SendTextMessageRequest.Text(message)
        );
    }

}
