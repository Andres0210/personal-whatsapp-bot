package com.autoflowbot.chat_service.repository;

import com.autoflowbot.chat_service.model.WhatsappMessages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WhatsappMessageRepository extends JpaRepository<WhatsappMessages, Long> {
}
