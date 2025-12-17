package com.autoflowbot.chat_service.dto.whatsapp_message;


import com.fasterxml.jackson.annotation.JsonProperty;

public record SendTextMessageRequest(

        @JsonProperty("messaging_product")
        String messagingProduct,

        @JsonProperty("recipient_type")
        String recipientType,

        String to,

        String type,

        Text text
) {
    public record Text(
            @JsonProperty("body")
            String body
    ) {
    }
}
