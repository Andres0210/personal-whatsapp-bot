package com.autoflowbot.chat_service.dto.whatsapp_message;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageDto {
    private String from;
    private String id;
    private String timestamp;
    private String type;
    private TextDto text;
}
