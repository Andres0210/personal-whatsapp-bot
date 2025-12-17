package com.autoflowbot.chat_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "whatsapp_message")
public class WhatsappMessages {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message_id", nullable = false)
    private String messageId;

    @Column(name = "from_wa_id", nullable = false)
    private String fromWaId;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "phone_number_id")
    private String phoneNumberId;

    @Column(name = "message_type")
    private String type;

    @Column(name = "text_body", columnDefinition = "TEXT")
    private String textBody;

    @Column(name = "timestamp")
    private String  timestamp;
}
