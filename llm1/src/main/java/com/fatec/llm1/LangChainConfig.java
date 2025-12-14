package com.fatec.llm1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

@Configuration
public class LangChainConfig {

    @Bean
    ChatLanguageModel chatLanguageModel() {
    	String apiKey = System.getenv("OPENAI_API_KEY");
    	System.out.println(">>>>>> apikey => " + apiKey);
        return OpenAiChatModel.builder()
                .apiKey(apiKey) // ou injete via variável de ambiente
                .modelName("gpt-4o-mini")
                .temperature(0.7)
                .logRequests(true)
                .logResponses(true)
                .build();
    }
}