package com.autoflowbot.chat_service.client;

import com.autoflowbot.chat_service.dto.whatsapp_message.Answer;
import com.autoflowbot.chat_service.dto.whatsapp_message.SendTextMessageRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class MetaWhatsappClient {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public MetaWhatsappClient(WebClient webClient, ObjectMapper objectMapper) {
        this.webClient = webClient;
        this.objectMapper = objectMapper;
    }

    public void sendTextMessage(
            String baseUrl,
            String token,
            String phoneNumberId,
            SendTextMessageRequest request
    ) throws JsonProcessingException {

        String url = baseUrl + "/" + phoneNumberId + "/messages";

        log.info("➡️ POST WhatsApp Meta API: {}", url);

        log.info("➡️ Enviando a Meta:\n{}", objectMapper.writeValueAsString(request));

        webClient.post()
                .uri(url)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchangeToMono(response -> {
                    if (response.statusCode().is2xxSuccessful()) {
                        return response.bodyToMono(String.class)
                                .doOnNext(body ->
                                        log.info("✅ Respuesta Meta: {}", body));
                    } else {
                        return response.bodyToMono(String.class)
                                .doOnNext(errorBody -> {
                                    log.error("❌ Error Meta [{}]: {}",
                                            response.statusCode(),
                                            errorBody);
                                })
                                .then(Mono.error(new RuntimeException("Error Meta WhatsApp")));
                    }
                })
                .block();
    }

    public Answer sendMessageToAi(String message, String username, String name) {

        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("localhost")
                        .port(8080)
                        .path("/api/rag/amilcar/chat")
                        .queryParam("message", message)
                        .queryParam("name", name)
                        .build())
                .header("username", username)
                .retrieve()
                .bodyToMono(Answer.class)
                .block();
    }
}
