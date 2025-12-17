package com.autoflowbot.chat_service.dto.whatsapp_message;

import lombok.Data;

import java.util.List;

@Data
public class WhatsappWebhookDto {
    private String object;
    private List<EntryDto> entry;
}
