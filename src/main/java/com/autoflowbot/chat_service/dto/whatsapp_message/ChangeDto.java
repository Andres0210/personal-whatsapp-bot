package com.autoflowbot.chat_service.dto.whatsapp_message;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangeDto {
    private String field;
    private ValueDto value;
}
