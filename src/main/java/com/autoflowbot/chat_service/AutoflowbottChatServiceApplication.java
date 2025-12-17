package com.autoflowbot.chat_service;

import com.autoflowbot.chat_service.config.WhatsappMetaProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
public class AutoflowbottChatServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AutoflowbottChatServiceApplication.class, args);
	}

}
