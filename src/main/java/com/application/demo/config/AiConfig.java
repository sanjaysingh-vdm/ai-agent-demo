package com.application.demo.config;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Value("${ollama.api.base-url}")
    private String baseUrl;

    @Value("${ollama.api.key}")
    private String apiKey;

    @Value("${ollama.model-name}")
    private String modelName;

    @Value("${ollama.temperature}")
    private Double temperature;

    @Bean
    public ChatLanguageModel chatClient() {
        return OpenAiChatModel.builder()
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .modelName(modelName)
                .temperature(temperature)
                .build();
    }
}