package com.autoflowbot.chat_service.dto.whatsapp_message;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EntryDto {
    private String id;
    private List<ChangeDto> changes;
}
