package com.autoflowbot.chat_service.dto.whatsapp_message;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactDto {
    private ProfileDto profile;
    private String wa_id;
}
