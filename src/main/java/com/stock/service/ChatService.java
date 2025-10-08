//package com.stock.service;
//
//import com.stock.dto.ChatRequest;
//
//import com.stock.dto.ChatResponse;
//import com.stock.dto.ChatRequest.Message;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClientResponseException;
//import reactor.core.publisher.Mono;
//
//import java.util.List;
//
//@Service
//public class ChatService {
//
//    private final WebClient webClient;
//
//    public ChatService(WebClient.Builder webClientBuilder,
//                       @Value("${openai.api.url}") String apiUrl,
//                       @Value("${openai.api.key}") String apiKey) {
//
//        this.webClient = webClientBuilder
//                .baseUrl(apiUrl)
//                .defaultHeader("Authorization", "Bearer " + apiKey)
//                .defaultHeader("Content-Type", "application/json")
//                .build();
//    }
//
//    public Mono<String> chat(String userMessage) {
//        ChatRequest request = new ChatRequest(
//            "gpt-3.5-turbo",
//            List.of(new Message("user", userMessage)),
//            0.7
//        );
//
//        return webClient.post()
//                .bodyValue(request)
//                .retrieve()
//                .bodyToMono(ChatResponse.class)
//                .map(response -> response.getChoices().get(0).getMessage().getContent())
//                .onErrorResume(WebClientResponseException.TooManyRequests.class, error -> {
//                    System.err.println("Rate limit hit: " + error.getMessage());
//                    return Mono.just("⚠️ Too many requests. Please slow down and try again shortly.");
//                })
//                .onErrorResume(WebClientResponseException.class, error -> {
//                    System.err.println("API error: " + error.getStatusCode() + " - " + error.getResponseBodyAsString());
//                    return Mono.just("❌ OpenAI API error: " + error.getStatusCode());
//                })
//                .onErrorResume(Exception.class, error -> {
//                    error.printStackTrace();
//                    return Mono.just("🚨 An unexpected error occurred.");
//                });
//    }
//
//}
package com.stock.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    private final WebClient webClient;

    public ChatService(WebClient.Builder webClientBuilder,
                       @Value("${gemini.api.url}") String apiUrl,
                       @Value("${gemini.api.key}") String apiKey) {

        this.webClient = webClientBuilder
                .baseUrl(apiUrl + "?key=" + apiKey) // Gemini key goes in the query param
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public Mono<String> chat(String userMessage) {
        // Gemini expects a payload like:
        Map<String, Object> request = Map.of(
            "contents", List.of(Map.of(
                "parts", List.of(Map.of("text", userMessage))
            ))
        );

        return webClient.post()
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    try {
                        // Parse Gemini response
                        List candidates = (List) response.get("candidates");
                        Map candidate = (Map) candidates.get(0);
                        Map content = (Map) candidate.get("content");
                        List parts = (List) content.get("parts");
                        Map part = (Map) parts.get(0);
                        return part.get("text").toString();
                    } catch (Exception e) {
                        return "⚠️ Could not parse Gemini response.";
                    }
                })
                .onErrorResume(WebClientResponseException.TooManyRequests.class, error -> {
                    System.err.println("Rate limit hit: " + error.getMessage());
                    return Mono.just("⚠️ Too many requests. Please slow down and try again.");
                })
                .onErrorResume(WebClientResponseException.class, error -> {
                    System.err.println("API error: " + error.getStatusCode() + " - " + error.getResponseBodyAsString());
                    return Mono.just("❌ Gemini API error: " + error.getStatusCode());
                })
                .onErrorResume(Exception.class, error -> {
                    error.printStackTrace();
                    return Mono.just("🚨 An unexpected error occurred.");
                });
    }
}
