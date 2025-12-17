package com.autoflowbot.chat_service.mapper;

import com.autoflowbot.chat_service.dto.whatsapp_message.WhatsappWebhookDto;
import com.autoflowbot.chat_service.model.WhatsappMessages;
import org.springframework.stereotype.Component;


@Component
public class WhatsappMessageMapper {

    public WhatsappMessages fromWebhookDto(WhatsappWebhookDto webhookDto) {
        var entry = webhookDto.getEntry().get(0);
        var change = entry.getChanges().get(0);
        var value = change.getValue();
        var message = value.getMessages().get(0);
        var contact = value.getContacts().get(0);
        var metadata = value.getMetadata();

        WhatsappMessages entity = new WhatsappMessages();

        entity.setMessageId(message.getId());
        entity.setFromWaId(message.getFrom());
        entity.setUserName(contact.getProfile().getName());
        entity.setPhoneNumberId(metadata.getPhone_number_id());
        entity.setType(message.getType());
        entity.setTextBody(
                message.getText() != null ? message.getText().getBody() : null
        );
        entity.setTimestamp(message.getTimestamp());

        return entity;
    }
}
