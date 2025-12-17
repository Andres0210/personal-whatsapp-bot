package com.autoflowbot.chat_service.dto.whatsapp_message;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ValueDto {
    private String messaging_product;
    private MetadataDto metadata;
    private List<ContactDto> contacts;
    private List<MessageDto> messages;
}
