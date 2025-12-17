package com.autoflowbot.chat_service.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "whatsapp.meta")
public class WhatsappMetaProperties {

    private String baseUrl;
    private String token;
    private String phoneNumberId;
    private String wabaId;

}
